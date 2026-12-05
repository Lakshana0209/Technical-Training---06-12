# MediCare HMS — Full-Stack Hospital Management System

A runnable assessment-ready full-stack project built with **Java 17, Spring Boot, Spring Data JPA, MySQL, HTML, CSS and JavaScript**.

The frontend is served by Spring Boot from `src/main/resources/static`, so you run one application and open one URL. The backend exposes REST APIs and stores data in MySQL. An H2 in-memory profile is also provided for a quick demo if MySQL is not installed/configured.

## Features
- Dashboard with patient, doctor, appointment and billing summaries
- Register and list patients
- Add and list doctors
- Book and cancel appointments
- Prevent a doctor from receiving two active appointments at the exact same date/time
- Create and list bills
- REST API layer, service layer, repository layer, entity models and validation
- HLD, LLD, class diagram, API design and SQL schema documentation

## Requirements
- JDK 17 or later
- Maven 3.8+
- MySQL 8+ (optional if using the H2 demo profile)

## 1. Configure MySQL
Start the MySQL service, then open MySQL Workbench or the MySQL command line and run:

```sql
CREATE DATABASE hospital_management;
```

The application uses:
- Host: `localhost`
- Port: `3306`
- Database: `hospital_management`
- Username: `root`
- Password: configured through environment variable `DB_PASSWORD`

Set the password in PowerShell before running (replace the example with your own MySQL password):

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

If your MySQL username is not `root`, set `$env:DB_USERNAME="your_username"` too.

The tables are created/updated automatically by Spring Data JPA (`ddl-auto=update`).

## 2. Run the full-stack application (MySQL)
Open PowerShell in the project root:

```powershell
mvn spring-boot:run
```

Open this in your browser:

```text
http://localhost:8080
```

## 3. Run a quick demo without MySQL
This uses temporary in-memory H2 data, which resets when the application stops:

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=demo"
```

Then open `http://localhost:8080`.

## 4. Build an executable JAR

```powershell
mvn clean package
java -jar target/hospital-management-system-1.0.0.jar
```

For the demo profile:

```powershell
java -jar target/hospital-management-system-1.0.0.jar --spring.profiles.active=demo
```

## 5. PowerShell checks

```powershell
java -version
mvn -version
```

If `mvn` is not recognized, install Maven and add its `bin` folder to PATH, or use the Maven installation provided by your IDE.

## Project structure

```text
HospitalManagementSystem_FullStack/
├── docs/                         # HLD, LLD, API and DB design
├── src/main/java/com/hms/
│   ├── config/
│   ├── controller/
│   ├── dto/
│   ├── entity/
│   ├── exception/
│   ├── repository/
│   └── service/
├── src/main/resources/
│   ├── static/                   # Frontend UI
│   ├── application.properties
│   └── application-demo.properties
├── pom.xml
└── README.md
```

## Main REST endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/dashboard` | Dashboard summary |
| GET/POST | `/api/patients` | List/register patients |
| GET | `/api/patients/{id}` | Patient details |
| GET/POST | `/api/doctors` | List/add doctors |
| GET/POST | `/api/appointments` | List/book appointments |
| PATCH | `/api/appointments/{id}/cancel` | Cancel appointment |
| GET/POST | `/api/bills` | List/create bills |

## HLD and LLD
See the `docs/` folder:
- `HLD.md` — architecture and workflows
- `LLD.md` — classes, responsibilities and relationships
- `CLASS_DIAGRAM.mmd` — Mermaid UML class diagram
- `API_DESIGN.md` — endpoint details and examples
- `DATABASE_SCHEMA.sql` — relational schema reference

## Important scope and security note
This is an educational assessment project, not a production-ready clinical system. It does not include authentication, role-based authorization, audit logging, encryption, payment gateway integration, or compliance controls. Do not enter real patient medical information. Before real-world use, add those protections, transactional booking constraints, backups and security review.
