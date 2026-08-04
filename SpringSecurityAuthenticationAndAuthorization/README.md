# Spring Security Authentication and Authorization

This is a demonstration project showcasing how to implement Role-Based Authentication and Authorization using Spring Security in a Spring Boot application.

## Features

- **In-Memory Authentication:** Uses `InMemoryUserDetailsManager` to store user credentials and roles.
- **Role-Based Authorization:** Restricts access to specific endpoints based on user roles (`user` vs `admin`).
- **REST Endpoints:**
  - `/api/show`: Accessible only by users with the `user` role.
  - `/api/dontshow`: Accessible only by users with the `admin` role.
- **Form Login:** Secures endpoints with a default login form.

## Credentials
- **User:**
  - Username: `user`
  - Password: `user123`
- **Admin:**
  - Username: `admin`
  - Password: `admin@123`

## Getting Started

### Prerequisites
- Java 17
- Maven

### Running the Application

1. Clone the repository.
2. Navigate to the project directory.
3. Build and run using Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Access the application at `http://localhost:8080/api/show` or `http://localhost:8080/api/dontshow`. You will be prompted to log in.

## Built With
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Security](https://spring.io/projects/spring-security)
