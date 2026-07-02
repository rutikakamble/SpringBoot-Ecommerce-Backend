# 🛒 Spring Boot Ecommerce Backend API

A secure and scalable Ecommerce REST API built with Spring Boot that supports JWT Authentication, Role-Based Authorization, Product Management, Shopping Cart, Wishlist, Orders, Payments, Reviews, Email Notifications, and Swagger (OpenAPI) Documentation.

## 📖 Project Overview

This project is a backend Ecommerce REST API developed using Spring Boot. It provides secure user authentication with JWT, role-based authorization for Admin and User, product management, shopping cart, wishlist, order processing, payment handling, review management, email notifications, and API documentation using Swagger.

The project follows a layered architecture using Controllers, Services, Repositories, DTOs, and Entities to ensure clean, maintainable, and scalable code.

## ✨ Features

- 👤 User Registration & Login
- 🔐 JWT Authentication
- 🛡️ Role-Based Authorization (ADMIN / USER)
- 📦 Product Management (CRUD)
- 🛒 Shopping Cart Management
- ❤️ Wishlist Management
- 📋 Order Management
- 💳 Payment Module
- ⭐ Product Reviews & Ratings
- 📧 Email Service Integration
- 🖼️ Image Upload
- 📖 Swagger API Documentation
- ⚠️ Global Exception Handling

## 🛠️ Tech Stack

### Backend
- Java 20
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

### Authentication & Security
- JWT (JSON Web Token)
- Role-Based Authorization

### Database
- MySQL

### Build Tool
- Maven

### API Documentation
- Swagger (OpenAPI)

### Development Tools
- Eclipse IDE
- Postman
- Git
- GitHub

## 📂 Project Structure

The project follows a layered architecture:

- 📁 Controller – Handles REST API requests
- 📁 Service – Contains business logic
- 📁 Repository – Database operations using Spring Data JPA
- 📁 Entity – Database models
- 📁 DTO – Data Transfer Objects
- 📁 Security – JWT Authentication & Authorization
- 📁 Exception – Global Exception Handling
- 📁 Config – Swagger, Security, and Web Configuration

## 📚 API Modules

The application provides the following REST API modules:

- 👤 User Management
- 📦 Product Management
- 🛒 Shopping Cart
- ❤️ Wishlist Management
- 📋 Order Management
- 💳 Payment Management
- ⭐ Review & Rating Management
- 👨‍💼 Admin Dashboard
- 📧 Email Service
 
## 🔐 Authentication & Authorization

The application uses JWT (JSON Web Token) for secure authentication and role-based authorization.

### Supported Roles

- 👤 USER
- 👨‍💼 ADMIN

### Security Features

- JWT Token Authentication
- Role-Based Access Control
- Protected REST APIs
- Secure Login System
  
## 🗄️ Database

The project uses **MySQL** as the relational database.

Spring Data JPA and Hibernate are used for database operations and ORM mapping.

## 🚀 How to Run

1. Clone this repository.
2. Open the project in Eclipse or IntelliJ IDEA.
3. Configure MySQL credentials in `application.properties`.
4. Run the Spring Boot application.
5. Access the APIs using Postman or Swagger UI.

## 👩‍💻 Author

**Rutika Kamble**

Java Backend Developer

**GitHub Repository:**  
[SpringBoot-Ecommerce-Backend](https://github.com/rutikakamble/SpringBoot-Ecommerce-Backend)
