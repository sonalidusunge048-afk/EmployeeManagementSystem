# Employee Management System REST API

A robust, enterprise-grade RESTful API built with **Java 17**, **Spring Boot 3.3.2**, **Spring Data JPA**, and **Spring Security** with **JWT (JSON Web Token)** authorization.

---

## 🚀 Key Features

*   **User Authentication & Security**: Secure User Registration and Login endpoints using **BCrypt Password Hashing** and **JWT (JSON Web Tokens)**.
*   **Employee Records (CRUD)**: Create, Read, Update, and Delete employees with data fields: `id`, `name`, `email`, `department`, `position`, `salary`, and `dateOfJoining`.
*   **Pagination & Sorting**: Paginated and sorted endpoint for listing employees matching strict performance standards.
*   **Data Validation**: Complete request body validation with expressive error handling.
*   **Global Exception Handling**: Custom errors and standard error payloads.
*   **Testing Coverage**: Unit tests for both Service and Repository layers using **JUnit 5** and **Mockito**.

---

## 🛠️ Tech Stack & Dependencies

*   **JVM Language**: Java 17+ (defined in `pom.xml` properties)
*   **Backend Framework**: Spring Boot 3.3.2
*   **Data Access**: Spring Data JPA / Hibernate
*   **Database**:
    *   **MySQL** (Active by default, auto-create schema config)
    *   **H2 In-Memory** (Alternative option included in `properties`)
*   **Security**: Spring Security & standard JWT authentication (`jjwt` dependency)
*   **Boilerplate reduction**: Project Lombok (needs annotation processing enabled)
*   **Dependency Management**: Maven

---

## 🔌 Running in IntelliJ IDEA

To run the project in IntelliJ IDEA, please use the following steps:

1.  **Open the Project**:
    *   Open IntelliJ IDEA, select **Open** or **Import**, and choose the directory `EmployeeManagementSystem` containing `pom.xml`.
2.  **SDK Setup**:
    *   Ensure your Project SDK/JDK is set to **Java 17** or higher. We've preconfigured the project setting files (`.idea/misc.xml`) to target JDK 17 automatically.
3.  **Lombok Annotation Processing**:
    *   Go to **Settings/Preferences** (`Ctrl + Alt + S` / `Cmd + ,`).
    *   Navigate to **Build, Execution, Deployment** ➡️ **Compiler** ➡️ **Annotation Processors**.
    *   Ensure **Enable annotation processing** is checked. (This configuration has also been pre-applied in `.idea/compiler.xml`).
4.  **Available Run Configurations**:
    *   We have bundled three pre-configured run configurations which will appear automatically in your run widget:
        *   **`EmployeeManagementSystemApplication`**: Standard java entrypoint config.
        *   **`EmployeeManagementSystemApplication (Spring Boot)`**: Dedicated Spring Boot configuration (IntelliJ Ultimate).
        *   **`Maven: spring-boot:run`**: Command line maven execution runner (works regardless of SDK settings).

---

## 🗄️ Database Configuration

By default, the application is configured to connect to **MySQL** (using database name `ems_db`, username `sonali`, and password `sonali123` with auto-update option).

If you want to run the application immediately **without** setting up a local MySQL instance:
1.  Open `src/main/resources/application.properties`.
2.  Comment out the MySQL section (lines 4-9).
3.  Uncomment the H2 In-Memory configuration segment (lines 12-17).
4.  Run the application. The schema will be created in RAM automatically, and the H2 console will be available at `http://localhost:8080/h2-console`.

---

## 📮 Postman Collection for Testing

We have included a postman collection file at the root level of this project repo:
📁 `Employee_Management_System_API.postman_collection.json`

### Import & Test Flow:
1.  Import the JSON collection into your Postman client workspace.
2.  **Login Automatic token caching**:
    *   Send the `Register User` request to create credentials.
    *   Send the `Login User` request.
    *   The collection is configured with a **Post-request Test script** which automatically extracts the JWT `accessToken` response and saves it as a collection variable (`{{token}}`).
3.  All subsequent `Employees` endpoints automatically reference `{{token}}` in their Bearer Auth header, making it seamless to run and demonstrate directly in your interview without manually pasting variables.
