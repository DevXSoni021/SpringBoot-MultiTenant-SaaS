# 🏢 SpringBoot Multi-Tenant SaaS Platform

A comprehensive **Spring Boot** application demonstrating **dynamic multi-tenancy** with database-per-tenant architecture, complete with JWT authentication and Spring Security integration.

## 🎯 Overview

This project implements a **SaaS (Software as a Service)** model where each tenant (client) has their own isolated database. The solution provides complete data isolation while maintaining a single application instance that serves multiple tenants securely.

### Key Features

- 🔐 **Database-per-tenant** architecture for complete data isolation
- 🛡️ **JWT-based authentication** with Spring Security
- 🏗️ **Dynamic tenant resolution** at runtime
- 📊 **Multi-database support** (MySQL, PostgreSQL)
- 🔄 **Automatic tenant switching** based on user context
- 🎨 **RESTful API** design

## 🎯 Goals

- ✅ Achieve **SaaS Model** with client-wise different databases
- ✅ Support **multiple schemas** within a single database
- ✅ Connect to **multiple databases** dynamically
- ✅ Ensure **complete data isolation** between tenants
- ✅ Provide **secure authentication** and authorization

## 🏗️ What is Multi-Tenancy?

**Multi-tenancy** is an architecture where a single application instance serves multiple customers (tenants). Each tenant feels like they have a dedicated application, while in reality, they share the same codebase and infrastructure.

### Benefits:
- **Cost-effective**: Shared infrastructure reduces operational costs
- **Scalable**: Easy to add new tenants without additional deployments
- **Maintainable**: Single codebase to maintain and update
- **Isolated**: Complete data separation between tenants

## 🛠️ Technology Stack

| Category | Technology |
|----------|------------|
| **Language** | Java 11+ |
| **Framework** | Spring Boot 2.x |
| **Security** | Spring Security + JWT |
| **Persistence** | Spring Data JPA + Hibernate |
| **Databases** | MySQL, PostgreSQL |
| **Build Tool** | Maven |
| **IDE** | IntelliJ IDEA |

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- MySQL/PostgreSQL database
- IDE (IntelliJ IDEA recommended)

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd springboot-multitenant-saas
   ```

2. **Configure databases**
   - Update `application.yml` with your database configurations
   - Create master tenant database
   - Set up tenant-specific databases

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the API**
   - Base URL: `http://localhost:8080`
   - API Documentation: Available at `/swagger-ui.html`

## 📁 Project Structure

```
src/main/java/com/devashish/dynamic/multitenant/
├── controller/          # REST API controllers
├── dto/                # Data Transfer Objects
├── security/           # JWT & Spring Security configuration
├── mastertenant/       # Master tenant management
├── tenant/            # Tenant-specific entities & services
├── util/              # Utility classes
└── constant/          # Application constants
```

## 🔧 Configuration

### Database Configuration
- **Master Database**: Stores tenant information and configurations
- **Tenant Databases**: Individual databases for each tenant
- **Dynamic Switching**: Automatic database switching based on tenant context

### Security Configuration
- **JWT Tokens**: Stateless authentication
- **Role-based Access**: Tenant-specific authorization
- **Request Interceptors**: Automatic tenant resolution

## 📚 Additional Resources

- **Spring Initializr**: [https://start.spring.io/](https://start.spring.io/)
- **Detailed Article**: [Dynamic Multi-Tenancy with Spring Boot](https://dzone.com/articles/dynamic-multi-tenancy-using-java-spring-boot-sprin)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

**Built with ❤️ using Spring Boot**
