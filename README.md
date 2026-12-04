# Hospital Management System

A web-based Hospital Management System developed using Java Spring Boot, MySQL, HTML, CSS, Bootstrap 5 and JavaScript. The application helps manage patient records, perform CRUD operations and generate patient reports.

## Features

- Register new patients.
- View all registered patients.
- Search and retrieve patients by ID.
- Update patient information.
- Delete patient records.
- Generate admission-date reports.
- Filter patients by ailment.
- Filter patients by assigned doctor.
- Generate doctor-wise patient count.
- Validate patient information on both frontend and backend.
- Responsive user interface.

## Technologies Used

**Frontend**
- HTML5
- CSS3
- Bootstrap 5
- Vanilla JavaScript
- Fetch API

**Backend**
- Java 21
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA
- Jakarta Bean Validation

**Database**
- MySQL

**Development Tools**
- IntelliJ IDEA
- MySQL Workbench
- Postman
- Git and GitHub

## Project Structure

```text
hospital-management/
├── src/
│   └── main/
│       ├── java/com/hospital/management/
│       │   ├── controller/
│       │   ├── dto/
│       │   ├── entity/
│       │   ├── exception/
│       │   ├── repository/
│       │   ├── service/
│       │   └── HospitalManagementApplication.java
│       │
│       └── resources/
│           ├── static/
│           │   ├── css/style.css
│           │   ├── js/app.js
│           │   └── index.html
│           └── application.properties
│
├── pom.xml
└── README.md
```

## Patient Database Fields

| Field | Description |
|---|---|
| PatientID | Auto-generated patient ID |
| PatientName | Name of the patient |
| Age | Patient's age |
| Gender | Patient's gender |
| AdmissionDate | Date of admission |
| Ailment | Patient's medical condition |
| AssignedDoctor | Doctor assigned to the patient |

## REST API Endpoints

Base URL: `/api/v1/patients`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/patients` | Register a patient |
| GET | `/api/v1/patients` | Retrieve all patients |
| GET | `/api/v1/patients/{patientId}` | Retrieve patient by ID |
| PUT | `/api/v1/patients/{patientId}` | Update patient details |
| DELETE | `/api/v1/patients/{patientId}` | Delete a patient |
| GET | `/api/v1/patients/reports/admissions?start=&end=` | Admission-date report |
| GET | `/api/v1/patients/reports/ailment?ailment=` | Filter by ailment |
| GET | `/api/v1/patients/reports/doctor?doctor=` | Filter by doctor |
| GET | `/api/v1/patients/reports/doctor-count` | Doctor-wise patient count |

## Installation and Execution

### Prerequisites

- Java 21
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Maven

### Step 1: Clone the Repository

```bash
git clone https://github.com/shreesh-commits/hospital-management-system.git
```

Open the project in IntelliJ IDEA.

### Step 2: Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE hospital_db;
```

### Step 3: Configure Database Credentials

The application uses the `DB_PASSWORD` environment variable for the MySQL password.

Set the environment variable before running the application.

For Windows PowerShell:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

Do not upload actual database passwords or credentials to GitHub.

### Step 4: Run the Application

Open the terminal in the project root directory and execute:

```bash
mvnw.cmd spring-boot:run
```

Alternatively, run `HospitalManagementApplication.java` from IntelliJ IDEA.

### Step 5: Access the Application

Open your browser and visit:

```text
http://localhost:8080/
```

The Hospital Management System dashboard will be displayed.

## HTTP Status Codes

| Status Code | Description |
|---|---|
| 200 | Request successful |
| 201 | Patient created successfully |
| 204 | Patient deleted successfully |
| 400 | Invalid input or validation error |
| 404 | Patient not found |

## Project Objective

The objective of this project is to develop a simple and efficient web-based system for managing hospital patient information. It demonstrates REST API development, database integration, layered architecture, frontend-backend communication and data validation using modern Java technologies.

## Developed By

**Shreesh M G**

Department of Computer Science and Engineering

Alva's Institute of Engineering and Technology
## Application Screenshots

### 1. Hospital Dashboard
![Dashboard](screenshots/dashboard.png)

### 2. Patient Registration
![Patient Registration](screenshots/patient-registration.png)

### 3. Patient Records
![Patient Records](screenshots/patient-records.png)

### 4. Patient Reports
![Patient Reports](screenshots/patient-reports.png)

### 5. Database and Doctor-wise Patient Count
![Database and Doctor Count](screenshots/database-and-doctor-count.png)

## Live Demo

**Deployed Application:** [Click here to view Hospital Management System](https://hospital-management-system-production-46cf257c.up.railway.app/)