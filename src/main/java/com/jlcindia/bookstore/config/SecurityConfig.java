package com.jlcindia.bookstore.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.jlcindia.bookstore.security.CustomUserDetailsService;
import com.jlcindia.bookstore.security.JwtFilter;



@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true) // @PreAuthorize use karne ke liye
public class SecurityConfig extends WebSecurityConfigurerAdapter {
 
    @Autowired
    private CustomUserDetailsService userDetailsService;
 
    @Autowired
    private JwtFilter jwtFilter;
 
    @Value("${app.cors.allowed-origins}")
    private String allowedOrigins;
 
    // Password encrypt karne ke liye BCrypt use karo
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
 
    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }
 
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
    }
 
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            // CORS enable karo (React frontend ke liye)
            .cors().and()
            // CSRF disable karo (REST API mein use nahi hota)
            .csrf().disable()
            // Kaunse URLs ke liye login chahiye kaunse ke liye nahi
            .authorizeRequests()
                // Yeh URLs bina login ke access ho sakte hain
                .antMatchers("/api/auth/**").permitAll()
                .antMatchers("/api/books").permitAll()
                .antMatchers("/api/books/{id}").permitAll()
                .antMatchers("/api/books/search").permitAll()
                .antMatchers("/api/books/category/**").permitAll()
                // Admin wale URLs sirf ADMIN role ke liye
                .antMatchers("/api/admin/**").hasRole("ADMIN")
                // Baaki saari URLs ke liye login zaroori hai
                .anyRequest().authenticated()
            .and()
            // Session nahi banenge - JWT token use karenge
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            .and()
            // Har request pe pehle JWT filter chalega
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    }
 
    // CORS Configuration - React se API call allow karne ke liye
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList(allowedOrigins));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}