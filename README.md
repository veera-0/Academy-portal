# Academy Portal - Capstone Project

A comprehensive academic management system built with Spring Boot, designed to streamline the administration, faculty management, and student enrollment processes in educational institutions.

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [System Architecture](#system-architecture)
- [Project Structure](#project-structure)
- [Installation & Setup](#installation--setup)
- [Database Configuration](#database-configuration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [User Roles & Functionality](#user-roles--functionality)
- [Entity Relationships](#entity-relationships)
- [Key Components](#key-components)

## 🎯 Project Overview

Academy Portal is a full-stack web application that manages the complete lifecycle of academic programs, including:
- Student enrollment and registration
- Faculty hiring and assignment
- Module (Course) creation and management
- Batch (Class Section) creation and student allocation
- Performance reporting and tracking
- Administrative request processing

The application provides role-based access for administrators, faculty members, and students with a clean, user-friendly interface built with Thymeleaf templates.

## ✨ Features

### Core Functionality

**📚 Module Management**
- Create and manage academic modules/courses
- Define module duration, description, and metadata
- View all available modules with details

**👥 Faculty Management**
- Register and manage faculty members
- Assign faculty to modules
- Track faculty information (contact, joining date, credentials)
- Module assignment capabilities

**🎓 Student Management**
- Student registration and enrollment
- Student profile management
- Module enrollment tracking
- Gender and contact information management

**📊 Batch Management**
- Create batches/sections within modules
- Define batch scheduling (hours per day)
- Allocate students to batches
- Manage batch-faculty relationships

**📈 Reporting & Analytics**
- Generate performance reports
- Faculty ratings and feedback
- Student progress tracking
- Batch-wise analysis

**🔐 Admin Dashboard**
- Manage pending allocation requests
- Process batch allocations
- View system statistics
- User management (Admin, Faculty, Student)

**✔️ Request Processing**
- Handle module enrollment requests
- Batch allocation approval workflow
- Request status tracking

## 🛠 Tech Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Framework** | Spring Boot | 3.2.4 |
| **Language** | Java | 17 |
| **Build Tool** | Maven | 3.x |
| **Database** | MySQL | Latest JDBC Driver |
| **Alternative DB** | H2 | Runtime (Dev/Testing) |
| **ORM** | Spring Data JPA with Hibernate | 3.2.4 |
| **Web Template** | Thymeleaf | 3.1.x |
| **API Documentation** | Swagger 2.0 (Springfox) | 2.7.0 |
| **Project Management** | Lombok | Latest |
| **Testing** | JUnit 5, Spring Boot Test | 3.2.4 |

## 🏗 System Architecture

The application follows the **MVC (Model-View-Controller)** pattern with a **Service-Repository** layer architecture:

```
┌─────────────────────────────────────────┐
│      View Layer (Thymeleaf Templates)   │
│      └─ HTML/CSS/JavaScript             │
├─────────────────────────────────────────┤
│    Controller Layer (REST/Web Routes)   │
│    ├─ AdminController                   │
│    ├─ StudentController                 │
│    ├─ FacultyController                 │
│    ├─ BatchController                   │
│    ├─ ModuleController                  │
│    └─ ReportController                  │
├─────────────────────────────────────────┤
│   Service Layer (Business Logic)        │
│    ├─ AdminService                      │
│    ├─ StudentService                    │
│    ├─ FacultyService                    │
│    ├─ BatchService                      │
│    ├─ ModuleService                     │
│    ├─ ReportService                     │
│    └─ BatchAllocationService            │
├─────────────────────────────────────────┤
│  Repository Layer (Data Access)         │
│    ├─ AdminRepository                   │
│    ├─ StudentRepository                 │
│    ├─ FacultyRepository                 │
│    ├─ BatchRepository                   │
│    ├─ ModuleRepository                  │
│    ├─ ReportRepository                  │
│    └─ BatchAllocationRepository         │
├─────────────────────────────────────────┤
│  Entity Layer (Domain Models)           │
│    ├─ Admin                             │
│    ├─ Student                           │
│    ├─ Faculty                           │
│    ├─ Module                            │
│    ├─ Batch                             │
│    ├─ BatchAllocation                   │
│    ├─ Report                            │
│    └─ PendingRequest                    │
├─────────────────────────────────────────┤
│  Database Layer (MySQL)                 │
│    └─ academydb                         │
└─────────────────────────────────────────┘
```

## 📁 Project Structure

```
Academy-Portal/
├── src/
│   ├── main/
│   │   ├── java/com/academy/application/
│   │   │   ├── AcadmeyCapstoneApplication.java      (Main Entry Point)
│   │   │   ├── config/
│   │   │   │   └── SwaggerConfig.java               (Swagger Configuration)
│   │   │   ├── controller/                          (Request Handlers)
│   │   │   │   ├── AdminController.java
│   │   │   │   ├── StudentController.java
│   │   │   │   ├── FacultyController.java
│   │   │   │   ├── ModuleController.java
│   │   │   │   ├── BatchController.java
│   │   │   │   └── ReportController.java
│   │   │   ├── entity/                              (JPA Entities)
│   │   │   │   ├── Admin.java
│   │   │   │   ├── Student.java
│   │   │   │   ├── Faculty.java
│   │   │   │   ├── Module.java
│   │   │   │   ├── Batch.java
│   │   │   │   ├── BatchAllocation.java
│   │   │   │   ├── Report.java
│   │   │   │   └── PendingRequest.java
│   │   │   ├── exception/                           (Exception Handlers)
│   │   │   │   ├── ControllerException.java
│   │   │   │   ├── ControllerExceptionHandler.java
│   │   │   │   └── ServiceException.java
│   │   │   ├── repository/                          (Spring Data JPA)
│   │   │   │   ├── AdminRepository.java
│   │   │   │   ├── StudentRepository.java
│   │   │   │   ├── FacultyRepository.java
│   │   │   │   ├── ModuleRepository.java
│   │   │   │   ├── BatchRepository.java
│   │   │   │   ├── BatchAllocationRepository.java
│   │   │   │   └── ReportRepository.java
│   │   │   └── service/                             (Business Logic)
│   │   │       ├── AdminService.java
│   │   │       ├── StudentService.java
│   │   │       ├── FacultyService.java
│   │   │       ├── ModuleService.java
│   │   │       ├── BatchService.java
│   │   │       ├── BatchAllocationService.java
│   │   │       ├── ReportService.java
│   │   │       └── serviceImpl/
│   │   │           ├── AdminServiceImpl.java
│   │   │           ├── StudentServiceImpl.java
│   │   │           ├── FacultyServiceImpl.java
│   │   │           ├── ModuleServiceImpl.java
│   │   │           ├── BatchServiceImpl.java
│   │   │           ├── BatchAllocationServiceImpl.java
│   │   │           └── ReportServiceImpl.java
│   │   ├── resources/
│   │   │   ├── application.properties               (Application Configuration)
│   │   │   ├── templates/                           (Thymeleaf Templates)
│   │   │   │   ├── admin.html
│   │   │   │   ├── student.html
│   │   │   │   ├── faculty.html
│   │   │   │   ├── studentRegistration.html
│   │   │   │   ├── home.html
│   │   │   │   ├── login.html
│   │   │   │   ├── report.html
│   │   │   │   ├── reports.html
│   │   │   │   └── error.html
│   │   │   └── static/                              (Static Resources)
│   │   │       ├── styles.css                       (Global Styles)
│   │   │       ├── admin.css                        (Admin Styles)
│   │   │       ├── form.css                         (Form Styles)
│   │   │       └── module.css                       (Module Styles)
│   │   └── test/
│   │       └── java/                                (Unit Tests)
│   │           └── AcadmeyCapstoneApplicationTests.java
├── target/                                          (Compiled Classes & Build Output)
├── pom.xml                                          (Maven Configuration)
├── mvnw / mvnw.cmd                                  (Maven Wrapper)
└── README.md                                        (This File)
```

## 🚀 Installation & Setup

### Prerequisites

Ensure you have the following installed:
- **Java Development Kit (JDK) 17** or higher
- **Apache Maven 3.6+**
- **MySQL Server 8.0+**
- **Git** (for cloning)
- A code editor (VS Code, IntelliJ IDEA, Eclipse, etc.)

### Step 1: Clone the Repository

```bash
git clone <repository-url>
cd Academy-Portal
```

### Step 2: Install Dependencies

```bash
mvn clean install
```

This will download all dependencies specified in `pom.xml` and compile the project.

## 🗄 Database Configuration

### Create MySQL Database

1. Open MySQL Command Line or MySQL Workbench
2. Create the database:

```sql
CREATE DATABASE academydb;
```

### Configure Database Connection

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/academydb?useSSL=FALSE
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
```

**Configuration Parameters:**
- `url`: MySQL connection URL (update hostname/port if different)
- `username`: MySQL username (default: `root`)
- `password`: MySQL password (change if different)
- `ddl-auto`: 
  - `create`: Create new tables (deletes existing data)
  - `update`: Update existing tables (preserves data)
  - `create-drop`: Create tables and drop on shutdown

### Automatic Schema Creation

The application automatically creates tables on startup. Tables will be created based on entity definitions if `ddl-auto=update` is set.

## ▶️ Running the Application

### Option 1: Using Maven

```bash
mvn spring-boot:run
```

### Option 2: Building and Running JAR

```bash
mvn clean package
java -jar target/acadmey-capstone-0.0.1-SNAPSHOT.jar
```

### Option 3: Using IDE (IntelliJ/Eclipse/VS Code)

1. Right-click on `AcadmeyCapstoneApplication.java`
2. Select "Run As" → "Java Application"

### Access the Application

- **Web Application**: http://localhost:8090/AcademyPortal/
- **API Documentation**: http://localhost:8090/swagger-ui.html

## 📚 API Documentation

Swagger UI is integrated for API documentation and testing.

**Access Swagger UI:**
```
http://localhost:8090/swagger-ui.html
```

**Swagger JSON:**
```
http://localhost:8090/v2/api-docs
```

The API documentation provides:
- All available endpoints
- Request/response schemas
- Parameter descriptions
- Try-it-out functionality for testing

## 👤 User Roles & Functionality

### 1. **Admin Role**
**Responsibilities:**
- Create and manage modules
- Create batches within modules
- Register and manage faculty members
- Approve pending batch allocation requests
- View reports and system analytics
- Manage all users in the system

**Key Endpoints:**
- `/AcademyPortal/admin/module` - Module management
- `/AcademyPortal/admin/faculty` - Faculty management
- `/AcademyPortal/admin/requests` - Pending requests
- `/AcademyPortal/admin/reports` - View reports

### 2. **Faculty Role**
**Responsibilities:**
- View assigned modules
- Access student reports
- Submit performance ratings
- View batch assignments
- Update profile information

**Key Endpoints:**
- `/AcademyPortal/faculty/registrationForm` - Register faculty
- Faculty module assignments
- Report submission

### 3. **Student Role**
**Responsibilities:**
- Register and create account
- Enroll in available modules
- Request batch allocation
- View assigned batches
- Track performance reports

**Key Endpoints:**
- `/AcademyPortal/student/registrationForm` - Student registration
- Module enrollment
- Batch allocation requests

### 4. **Login/Authentication**
- **Login Page**: `/AcademyPortal/login`
- **Logout**: `/AcademyPortal/logout`

## 🔗 Entity Relationships

### Core Entities and Relationships

```
┌────────────┐
│   Admin    │
└────────────┘

┌────────────────────────────────────────────┐
│            Module                          │
│  (id, name, duration, description)        │
└────────────────────────────────────────────┘
           │
           │ 1:N (One Module → Many Batches)
           ▼
┌────────────────────────────────────────────┐
│            Batch                           │
│  (id, name, hoursPerDay)                  │
└────────────────────────────────────────────┘
           │
           └─────────┬──────────┐
                     │          │
                     │ N:M      │ 1:N
                     ▼          ▼
           ┌──────────────┐  ┌──────────────────────┐
           │   Student    │  │ BatchAllocation      │
           │              │  │ (student-batch link) │
           └──────────────┘  └──────────────────────┘

┌────────────────────────────────────────────┐
│            Faculty                         │
│  (id, name, email, contactNum, gender)   │
└────────────────────────────────────────────┘
           │
           │ N:M (Faculty can teach multiple modules)
           ▼
┌────────────────────────────────────────────┐
│            Module                          │
└────────────────────────────────────────────┘

┌────────────────────────────────────────────┐
│           Report                           │
│  (id, studentId, facultyId, rating, ...)  │
└────────────────────────────────────────────┘

┌────────────────────────────────────────────┐
│         PendingRequest                     │
│  (id, studentId, moduleId, status)        │
└────────────────────────────────────────────┘
```

### Entity Details

| Entity | Purpose | Key Fields |
|--------|---------|-----------|
| **Admin** | System administrators | id, username, password |
| **Student** | Learners in the system | id, firstName, lastName, email, age, gender, contactNumber, password |
| **Faculty** | Instructors | id, fullName, email, gender, contactNumber, dateOfJoin, userName, password |
| **Module** | Courses offered | id, moduleName, moduleDuration, moduleDescription |
| **Batch** | Class sections within modules | id, batchName, hoursPerDay, moduleId |
| **BatchAllocation** | Student-to-Batch assignments | id, studentId, batchId |
| **Report** | Performance records | id, studentId, facultyId, moduleId, batchId, rating |
| **PendingRequest** | Module enrollment requests | id, studentId, moduleId, status |

## 🔧 Key Components

### Controllers
All controllers are located in `com.academy.application.controller`:

1. **AdminController** - Admin dashboard and management operations
2. **StudentController** - Student registration and enrollment
3. **FacultyController** - Faculty registration and assignment
4. **ModuleController** - Course/module management
5. **BatchController** - Batch creation and management
6. **ReportController** - Report generation and viewing

### Services
Service implementations provide business logic:

- **AdminServiceImpl** - Admin operations
- **StudentServiceImpl** - Student management
- **FacultyServiceImpl** - Faculty management
- **ModuleServiceImpl** - Module operations
- **BatchServiceImpl** - Batch operations
- **BatchAllocationServiceImpl** - Batch allocation logic
- **ReportServiceImpl** - Report generation

### Repositories
Spring Data JPA repositories for database access:

- Provide CRUD operations
- Support custom query methods
- Enable pagination and filtering

### Exception Handling
- **ControllerException** - Controller-level errors
- **ServiceException** - Service-layer errors
- **ControllerExceptionHandler** - Global exception handling

## 🎨 Frontend

The application uses **Thymeleaf** for server-side templating:

### Template Features
- Form validation and submission
- Dynamic data rendering
- Conditional sections based on model attributes
- CSS styling with custom stylesheets

### Templates Available
- `home.html` - Landing page
- `login.html` - Authentication
- `admin.html` - Admin dashboard
- `student.html` - Student dashboard
- `faculty.html` - Faculty dashboard
- `studentRegistration.html` - Student enrollment form
- `report.html` / `reports.html` - Report pages
- `error.html` - Error handling

## 📝 Application Configuration

### Default Configuration (application.properties)

```properties
# Application Name
spring.application.name=acadmey-capstone

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/academydb?useSSL=FALSE
spring.datasource.username=root
spring.datasource.password=root

# Server
server.port=8090

# Hibernate
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update

# Swagger
springfox.documentation.swagger-ui.enabled=true
```

## 🧪 Testing

Run unit tests:

```bash
mvn test
```

Test class: `AcadmeyCapstoneApplicationTests.java`

## 🐛 Troubleshooting

### Common Issues

**Issue: Database Connection Error**
- Verify MySQL is running
- Check credentials in `application.properties`
- Ensure database `academydb` exists

**Issue: Port 8090 Already in Use**
- Change port in `application.properties`: `server.port=8091`
- Or kill process using the port

**Issue: Maven Build Failure**
- Clear cache: `mvn clean install`
- Verify Java version: `java -version` (should be 17+)

**Issue: Swagger UI Not Loading**
- Ensure `springfox-swagger-ui` dependency is present
- Check if Swagger is enabled in configuration

## 📧 Contact & Support

For issues, questions, or contributions, please contact the development team or create an issue in the repository.

## 📄 License

This project is part of an Academic Capstone. Check the institutional guidelines for usage and distribution rights.

---

**Last Updated:** March 2026  
**Current Version:** 0.0.1-SNAPSHOT  
**Status:** Active Development
