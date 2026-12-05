# Hospital Management System — LLD

## 1. Layers
- **Controller:** HTTP endpoints and request/response mapping.
- **DTO:** validated request objects; avoids binding web requests directly to entities.
- **Service:** business rules and orchestration.
- **Repository:** database access through Spring Data JPA.
- **Entity:** persistent domain objects.

## 2. Main classes

| Class | Responsibility |
|---|---|
| Patient | Patient entity |
| Doctor | Doctor entity |
| Appointment | Appointment entity and status |
| Bill | Billing entity and status |
| PatientController | Patient REST endpoints |
| DoctorController | Doctor REST endpoints |
| AppointmentController | Appointment REST endpoints |
| BillController | Billing REST endpoints |
| DashboardController | Dashboard summary endpoint |
| PatientService | Patient use cases |
| DoctorService | Doctor use cases |
| AppointmentService | Booking, validation and cancellation |
| BillingService | Bill creation and retrieval |
| GlobalExceptionHandler | Converts exceptions to useful HTTP responses |

## 3. Relationships
- Patient 1 — many Appointment.
- Doctor 1 — many Appointment.
- Patient 1 — many Bill.
- Each Appointment refers to one Patient and one Doctor.
- Each Bill refers to one Patient.

## 4. Appointment business rules
- Patient must exist.
- Doctor must exist.
- Appointment time must be in the future.
- A doctor cannot have another active appointment at the same timestamp.
- Cancelled appointments do not block a new booking at that timestamp.

## 5. Design principles
- Separation of concerns between controllers, services and repositories.
- Dependency injection through Spring.
- Encapsulation in entity classes.
- DTO validation at the API boundary.
- Repository abstraction reduces coupling to persistence details.

## 6. Production improvement
The sample performs a service-level conflict check. For concurrent production traffic, enforce booking uniqueness with a transactional slot model or database constraint/locking to avoid race conditions.
