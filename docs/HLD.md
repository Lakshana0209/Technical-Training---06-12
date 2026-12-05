# Hospital Management System — HLD

## 1. Goal
Provide a centralized application for basic hospital administration: patient registration, doctor directory, appointment scheduling and billing.

## 2. Actors
- Receptionist: registers patients and books/cancels appointments.
- Doctor: views appointment information (doctor portal can be added later).
- Billing staff: creates bills and checks billing status.
- Administrator: oversees hospital records and operations.

## 3. Functional requirements
1. Register and list patients.
2. Add and list doctors.
3. Book and cancel appointments.
4. Validate patient and doctor IDs before booking.
5. Prevent overlapping active appointments for the same doctor at the same timestamp.
6. Create and list patient bills.
7. Display dashboard counts and recent activity.

## 4. Non-functional requirements
- Maintainable layered architecture.
- Input validation and consistent error responses.
- Relational persistence through MySQL.
- Responsive browser UI.
- Production extension points for authentication, audit and monitoring.

## 5. Architecture

```mermaid
flowchart TB
    User[Receptionist / Admin / Billing Staff]
    Browser[HTML + CSS + JavaScript UI]
    Controller[Spring Boot REST Controllers]
    Service[Business Service Layer]
    Repository[Spring Data JPA Repositories]
    DB[(MySQL Database)]
    User --> Browser
    Browser -->|HTTP JSON| Controller
    Controller --> Service
    Service --> Repository
    Repository --> DB
```

The browser assets are served by the same Spring Boot application. This keeps the assessment setup simple: one backend process and one URL.

## 6. Main modules
- Patient module: create and retrieve patient details.
- Doctor module: create and retrieve doctors and specializations.
- Appointment module: book, list and cancel appointments.
- Billing module: create and list bills.
- Dashboard module: aggregate counts for the landing page.

## 7. Booking workflow
1. User selects a patient, doctor and future date/time.
2. Frontend sends a JSON POST request.
3. Controller validates request fields.
4. Service verifies patient and doctor exist.
5. Service checks for an active appointment for that doctor at that time.
6. Repository saves the appointment or the API returns a conflict error.
7. Frontend refreshes the appointment list and dashboard.

## 8. Deployment evolution
For this assessment, run the Spring Boot application locally. A production deployment could use a reverse proxy/load balancer, multiple stateless application instances, managed MySQL, TLS, centralized logging, monitoring, backups and identity management.
