
# E-Commerce Microservices Application

A full-stack E-Commerce application developed using **Spring Boot, Angular, and Keycloak**, following a microservices architecture. The application provides customer management, product and inventory management, and order processing with secure authentication and role-based access control.

---

## Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Features](#features)
- [Technologies](#technologies)
- [Services and Ports](#services-and-ports)
- [Application Screenshots](#application-screenshots)
- [Authentication and Security](#authentication-and-security)
- [Installation and Execution](#installation-and-execution)
- [Project Structure](#project-structure)
- [Author](#author)

---

## Overview

This project demonstrates the development of an E-Commerce application using a distributed microservices architecture.

Each microservice is responsible for a specific business domain and exposes REST APIs to communicate with other application components.

The Angular frontend provides an interface for managing customers, products, and orders, while Keycloak handles authentication and authorization.

## Architecture

The application consists of the following components:

- **Customer Service:** Manages customer information and customer-related operations.
- **Inventory Service:** Manages products and inventory data.
- **Order Service:** Handles order processing and order details.
- **Angular Frontend:** Provides the user interface and communicates with backend services.
- **Keycloak:** Manages authentication, users, roles, and access control.

### Architecture Diagram

```mermaid
flowchart TD
    U[User / Admin]
    FE[Angular Frontend :4200]
    KC[Keycloak :8180]

    CS[Customer Service]
    IS[Inventory Service :8087]
    OS[Order Service :8089]

    U --> FE
    FE <-->|Authentication| KC
    FE --> CS
    FE --> IS
    FE --> OS
    OS --> IS
```

---

## Features

### Customer Management
- Access customer-related functionality.
- Retrieve and display customer information.
- Manage customer data.

### Product and Inventory Management
- Display available products.
- Retrieve product information.
- Manage inventory data.

### Order Management
- Display the list of orders.
- View order identifiers, dates, statuses, and associated products.
- Access detailed order information.
- Display products included in an order.
- Calculate and display the total order amount.

### Authentication and Authorization
- Secure authentication using Keycloak.
- JWT-based authentication.
- Role-based access control.
- Support for USER and ADMIN roles.
- Protected application resources.

---

## Technologies

| Category | Technologies |
|---|---|
| Backend | Java 17, Spring Boot |
| Architecture | Microservices |
| Frontend | Angular, TypeScript, HTML, CSS |
| Security | Keycloak, Spring Security, OAuth2, JWT |
| Communication | REST APIs |
| Build Tool | Maven |
| Package Manager | npm |
| Version Control | Git, GitHub |

---

## Services and Ports

| Component | Port |
|---|---|
| Angular Frontend | 4200 |
| Keycloak | 8180 |
| Inventory Service | 8087 |
| Order Service | 8089 |
| Customer Service | Configured in application properties |

---

## Application Screenshots

### 1. Products Management

Displays the available products retrieved from the Inventory Service.

<p align="center">
  <img src="screens/products.png" width="850" alt="Products Management">
</p>



### 2. Orders Management

Displays the list of orders, including order ID, date, status, and number of products.

<p align="center">
  <img src="screens/orders.png" width="850" alt="Orders Management">
</p>

### 3. Order Details

Displays detailed information about a selected order, including its associated products and total amount.

<p align="center">
  <img src="screens/orders_details.png" width="850" alt="Order Details">
</p>

### 4. Keycloak Authentication

User authentication.

<p align="center">
  <img src="screens/user.png" width="850" alt="Keycloak Login">
</p>

### 5. Keycloak Administration

Keycloak administration interface for managing users, roles, and realm configurations.

<p align="center">
  <img src="screens/admin.png" width="850" alt="Keycloak Administration">
</p>

### 6. Keycloak Login
<p align="center">
  <img src="screens/login.png" width="850" alt="Keycloak Login">
</p>

---

## Authentication and Security

Keycloak is integrated into the application to centralize authentication and authorization.

The authentication workflow is as follows:

1. The user accesses the Angular application.
2. Unauthenticated users are redirected to Keycloak.
3. The user enters their credentials.
4. Keycloak authenticates the user.
5. Authentication tokens are used when accessing protected backend resources.
6. Spring Security validates access according to the configured roles and permissions.

### Application Roles

| Role | Description |
|---|---|
| USER | Access to features authorized for regular users. |
| ADMIN | Access to administrator-authorized features. |

---

## Installation and Execution

### Prerequisites

Make sure the following tools are installed:

- Java 17
- Maven
- Node.js and npm
- Angular CLI
- Keycloak

### 1. Clone the Repository

```bash
git clone https://github.com/HajarBoulmane/ecom-app.git
cd ecom-app
```

### 2. Start Keycloak

Start your Keycloak instance and make sure the realm, client, users, and roles are configured.

Keycloak:

```text
http://localhost:8180
```

### 3. Start Inventory Service

```bash
cd inventory-service
mvn spring-boot:run
```

Inventory Service:

```text
http://localhost:8087
```

### 4. Start Order Service

```bash
cd order-service
mvn spring-boot:run
```

Order Service:

```text
http://localhost:8089
```

### 5. Start Customer Service

Navigate to the Customer Service directory and execute:

```bash
mvn spring-boot:run
```

Make sure the configured port and database connection are correct.

### 6. Start Angular Frontend

Navigate to the Angular frontend directory:

```bash
npm install
ng serve
```

### 7. Access the Application

Open your browser:

```text
http://localhost:4200
```

Authenticate using a configured Keycloak account.

---

## Project Structure

```text
ecom-app/
│
├── customer-service/
│   └── src/
│
├── inventory-service/
│   └── src/
│
├── order-service/
│   └── src/
│
├── frontend/
│   └── src/
│
├── screens/
│   ├── products.png
│   ├── customers.png
│   ├── orders.png
│   ├── order-details.png
│   ├── keycloak-login.png
│   └── keycloak-admin.png
│
└── README.md
```

---

## Author

**Hajar Boulmane**

Software Engineering Student  
ENSET Mohammedia – Université Hassan II de Casablanca

GitHub: [HajarBoulmane](https://github.com/HajarBoulmane)

