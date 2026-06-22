package com.jlcindia.bookstore.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
 
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
 
// JWT = JSON Web Token
// Yeh class token banane aur check karne ka kaam karti hai
@Component
public class JwtUtil {
 
    // application.properties se secret key aayegi
    @Value("${app.jwt.secret}")
    private String secretKey;
 
    // application.properties se expiration time aayega
    @Value("${app.jwt.expiration}")
    private Long expirationTime;
 
    // Naya token banao - login hone ke baad
    public String generateToken(String email, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role); // role bhi token mein daalo
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();
    }
 
    // Token se email nikalo
    public String getEmailFromToken(String token) {
        return getAllClaims(token).getSubject();
    }
 
    // Token se role nikalo
    public String getRoleFromToken(String token) {
        return (String) getAllClaims(token).get("role");
    }
 
    // Token valid hai ya nahi check karo
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String email = getEmailFromToken(token);
        return email.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
 
    // Token expire hua hai ya nahi
    private boolean isTokenExpired(String token) {
        return getAllClaims(token).getExpiration().before(new Date());
    }
 
    // Token ke andar se saari information nikalo
    private Claims getAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token)
                .getBody();
    }
}
 