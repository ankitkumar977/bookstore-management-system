# 📚 BookStore Management System

<div align="center">

![Java](https://img.shields.io/badge/Java-8-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.18-green?style=for-the-badge&logo=springboot)
![React](https://img.shields.io/badge/React-18-blue?style=for-the-badge&logo=react)
![MySQL](https://img.shields.io/badge/MySQL-8.0-lightblue?style=for-the-badge&logo=mysql)
![JWT](https://img.shields.io/badge/JWT-Security-red?style=for-the-badge&logo=jsonwebtokens)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3-purple?style=for-the-badge&logo=bootstrap)

**A Full Stack BookStore Web Application built with Spring Boot & React**

</div>

---

## 📌 Table of Contents

- [About Project](#-about-project)
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Database Design](#-database-design)
- [API Endpoints](#-api-endpoints)
- [How to Run](#-how-to-run)
- [Screenshots](#-screenshots)
- [Developer](#-developer)

---

## 🎯 About Project

**BookStore Management System** is a complete full-stack web application that allows customers to browse, search, and purchase books online. It also provides a powerful Admin panel to manage books, orders, and users.

### What does it do?
- 👤 **Customers** can register, login, browse books, add to cart, and place orders
- 🔐 **Secure Authentication** using JWT Token + Spring Security
- 🛡️ **Role Based Access** — Admin and Customer have different permissions
- 📊 **Admin Dashboard** shows real-time stats like revenue, orders, and users

---

## ✨ Features

### 👥 Customer Features
| Feature | Description |
|---------|-------------|
| 📝 Register / Login | Secure account creation and login with JWT |
| 📚 Browse Books | View all books with cover image, price, category |
| 🔍 Search Books | Search by title or author name |
| 🏷️ Category Filter | Filter books by Fiction, Science, Technology, etc. |
| 🛒 Shopping Cart | Add books, update quantity, remove items |
| 📦 Place Order | Order with delivery address |
| 📋 Order History | View all past orders with status |

### 🔧 Admin Features
| Feature | Description |
|---------|-------------|
| 📊 Dashboard | Total users, books, orders, revenue stats |
| ➕ Add Book | Add new books with all details |
| ✏️ Edit Book | Update book information |
| 🗑️ Delete Book | Remove books from catalog |
| 📦 Manage Orders | View all orders, update status |
| 👥 View Users | See all registered customers |

---

## 🛠️ Tech Stack

### Backend
```
Java 8
Spring Boot 2.7.18
Spring Security
Spring Data JPA
Hibernate ORM
JWT (JJWT 0.9.1)
Lombok
Maven
```

### Frontend
```
React 18
React Router DOM 6
Axios
Bootstrap 5.3
Bootstrap Icons
Vite (Build Tool)
```

### Database
```
MySQL 8.0
```

---

## 📁 Project Structure

```
BookStore Management System/
│
├── backend/                                    ← Spring Boot Project
│   └── src/main/java/com/jlcindia/bookstore/
│       ├── BookstoreApplication.java           ← Main Entry Point
│       │
│       ├── controller/                         ← REST API Endpoints
│       │   ├── AuthController.java             ← Login, Register
│       │   ├── BookController.java             ← Book CRUD
│       │   ├── CartController.java             ← Cart Operations
│       │   ├── OrderController.java            ← Order Management
│       │   └── AdminController.java            ← Admin Dashboard
│       │
│       ├── service/                            ← Business Logic
│       │   ├── AuthService.java
│       │   ├── BookService.java
│       │   ├── CartService.java
│       │   └── OrderService.java
│       │
│       ├── repository/                         ← Database Operations
│       │   ├── UserRepository.java
│       │   ├── BookRepository.java
│       │   ├── CartRepository.java
│       │   └── OrderRepository.java
│       │
│       ├── model/                              ← Database Tables
│       │   ├── User.java
│       │   ├── Book.java
│       │   ├── Cart.java
│       │   ├── Order.java
│       │   └── OrderItem.java
│       │
│       ├── security/                           ← JWT Security
│       │   ├── JwtUtil.java
│       │   ├── JwtFilter.java
│       │   └── CustomUserDetailsService.java
│       │
│       ├── config/                             ← Security Config
│       │   └── SecurityConfig.java
│       │
│       └── dto/                                ← Data Transfer Objects
│           └── AuthDTO.java
│
├── frontend/bookStore-frontend/                ← React Project
│   └── src/
│       ├── pages/                              ← All Pages
│       │   ├── Home.jsx
│       │   ├── Books.jsx
│       │   ├── BookDetail.jsx
│       │   ├── Cart.jsx
│       │   ├── Orders.jsx
│       │   ├── Login.jsx
│       │   ├── Register.jsx
│       │   └── admin/
│       │       ├── AdminDashboard.jsx
│       │       ├── AdminBooks.jsx
│       │       └── AdminOrders.jsx
│       │
│       ├── components/                         ← Reusable Components
│       │   └── Navbar.jsx
│       │
│       ├── services/                           ← API Calls
│       │   └── api.js                          ← All Axios API calls
│       │
│       ├── context/                            ← Global State
│       │   └── AuthContext.js                  ← User Auth State
│       │
│       ├── App.jsx                             ← Routes Definition
│       └── main.jsx                            ← React Entry Point
│
└── README.md
```

---

## 🗄️ Database Design

```
┌─────────────┐       ┌─────────────┐       ┌─────────────┐
│    USERS    │       │    BOOKS    │       │    CART     │
│─────────────│       │─────────────│       │─────────────│
│ id (PK)     │       │ id (PK)     │       │ id (PK)     │
│ name        │       │ title       │       │ user_id(FK) │──→ USERS
│ email       │       │ author      │       │ book_id(FK) │──→ BOOKS
│ password    │       │ price       │       │ quantity    │
│ role        │       │ category    │       └─────────────┘
│ phone       │       │ stock       │
│ address     │       │ isbn        │
└──────┬──────┘       │ imageUrl    │
       │              │ publisher   │
       │              └──────┬──────┘
       │                     │
       ↓                     ↓
┌─────────────┐       ┌─────────────┐
│   ORDERS    │       │ ORDER_ITEMS │
│─────────────│       │─────────────│
│ id (PK)     │       │ id (PK)     │
│ user_id(FK) │──→    │ order_id(FK)│──→ ORDERS
│ total_amount│       │ book_id(FK) │──→ BOOKS
│ status      │       │ quantity    │
│ delivery_   │       │ price       │
│   address   │       └─────────────┘
│ order_date  │
└─────────────┘

Order Status: PENDING → CONFIRMED → SHIPPED → DELIVERED
                                            → CANCELLED
```

---

## 🌐 API Endpoints

### 🔐 Authentication
| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| POST | `/api/auth/register` | Register new user | No |
| POST | `/api/auth/login` | Login user | No |

### 📚 Books
| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| GET | `/api/books` | Get all books | No |
| GET | `/api/books/{id}` | Get book by ID | No |
| GET | `/api/books/search?keyword=xyz` | Search books | No |
| GET | `/api/books/category/{category}` | Books by category | No |
| POST | `/api/books/admin/books` | Add new book | Admin Only |
| PUT | `/api/books/admin/books/{id}` | Update book | Admin Only |
| DELETE | `/api/books/admin/books/{id}` | Delete book | Admin Only |

### 🛒 Cart
| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| GET | `/api/cart/{userId}` | Get user cart | Yes |
| POST | `/api/cart/add` | Add to cart | Yes |
| PUT | `/api/cart/update/{cartId}` | Update quantity | Yes |
| DELETE | `/api/cart/remove/{cartId}` | Remove item | Yes |
| DELETE | `/api/cart/clear/{userId}` | Clear cart | Yes |

### 📦 Orders
| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| POST | `/api/orders/place` | Place order | Yes |
| GET | `/api/orders/user/{userId}` | Get my orders | Yes |
| GET | `/api/orders/{orderId}` | Get order details | Yes |
| GET | `/api/orders/admin/all` | All orders | Admin Only |
| PUT | `/api/orders/admin/status/{id}` | Update status | Admin Only |

### 📊 Admin
| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| GET | `/api/admin/dashboard` | Dashboard stats | Admin Only |
| GET | `/api/admin/users` | All users | Admin Only |
| DELETE | `/api/admin/users/{id}` | Delete user | Admin Only |

---

## 🚀 How to Run

### Prerequisites
Make sure you have installed:
- ✅ Java 8 (JDK)
- ✅ Maven
- ✅ MySQL Server
- ✅ Node.js (v16+)
- ✅ Eclipse IDE
- ✅ VS Code

---

### Step 1: Database Setup

Open MySQL Workbench or MySQL Command Line and run:

```sql
CREATE DATABASE bookstore_db;
```

> Tables will be created automatically when backend starts!

---

### Step 2: Backend Setup (Eclipse)

1. Open Eclipse IDE
2. Go to `File → Import → Existing Maven Projects`
3. Select the `backend` folder
4. Open `src/main/resources/application.properties`
5. Update your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

6. Right click on project → `Run As → Spring Boot App`
7. You should see in console:

```
BookStore Application Started!
Backend running at: http://localhost:8080
```

---

### Step 3: Create Admin Account

After backend starts, run this SQL query to create admin:

```sql
USE bookstore_db;

INSERT INTO users (name, email, password, role, phone, address)
VALUES (
  'Admin',
  'admin@bookstore.com',
  '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iyt4X.d4VTI7BXfXF7TPfaXK4bJO',
  'ADMIN',
  '9999999999',
  'Admin Office'
);
```

**Admin Login Credentials:**
```
Email    : admin@bookstore.com
Password : admin123
```

---

### Step 4: Frontend Setup

Open VS Code Terminal and run:

```bash
cd frontend/bookStore-frontend

npm install

npm start
```

Frontend will start at: **http://localhost:3000**

---

### Step 5: Access the Application

| URL | Description |
|-----|-------------|
| `http://localhost:3000` | Customer Homepage |
| `http://localhost:3000/login` | Login Page |
| `http://localhost:3000/register` | Register Page |
| `http://localhost:3000/books` | All Books |
| `http://localhost:3000/cart` | Shopping Cart |
| `http://localhost:3000/orders` | My Orders |
| `http://localhost:3000/admin` | Admin Dashboard |

---

## 🔒 Security Features

- ✅ **JWT Token Authentication** — Stateless, secure token-based login
- ✅ **BCrypt Password Hashing** — Passwords never stored as plain text
- ✅ **Role Based Access Control** — USER and ADMIN have different access
- ✅ **JwtFilter** — Validates token on every incoming request
- ✅ **Protected Routes** — Frontend redirects unauthorized users
- ✅ **CORS Configuration** — Only allowed origins can call the API

---

## 🏗️ Architecture

```
React Frontend (port 3000)
        |
        | HTTP Request + JWT Token (Axios)
        ↓
Spring Boot Backend (port 8080)
        |
        ├── JwtFilter (validates token)
        ├── SecurityConfig (role check)
        ├── Controller Layer (REST endpoints)
        ├── Service Layer (business logic)
        └── Repository Layer (JPA queries)
                |
                ↓
        MySQL Database (port 3306)
```

---

## 👨‍💻 Developer

**Ankit Kumar**

- 🐙 GitHub: [@ankitkumar977](https://github.com/ankitkumar977)
- 📧 Project Link: [BookStore Management System](https://github.com/ankitkumar977/bookstore-management-system)

---

<div align="center">

**⭐ If you like this project, please give it a star on GitHub! ⭐**

Made with ❤️ using Spring Boot + React

</div>
