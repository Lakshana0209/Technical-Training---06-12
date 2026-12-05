# REST API Design

Base URL: `http://localhost:8080`

## Patients
- `GET /api/patients` — list patients
- `POST /api/patients` — create patient
- `GET /api/patients/{id}` — retrieve patient

Example POST body:
```json
{
  "name": "Ananya",
  "age": 25,
  "phone": "9876543210",
  "email": "ananya@example.com"
}
```

## Doctors
- `GET /api/doctors` — list doctors
- `POST /api/doctors` — create doctor

Example POST body:
```json
{
  "name": "Dr. Meera",
  "specialization": "Cardiology",
  "phone": "9876501234",
  "email": "meera@hospital.test"
}
```

## Appointments
- `GET /api/appointments` — list appointments
- `POST /api/appointments` — book appointment
- `PATCH /api/appointments/{id}/cancel` — cancel appointment

Example POST body:
```json
{
  "patientId": 1,
  "doctorId": 1,
  "appointmentDateTime": "2026-12-06T10:30:00",
  "reason": "General consultation"
}
```

## Bills
- `GET /api/bills` — list bills
- `POST /api/bills` — create bill

Example POST body:
```json
{
  "patientId": 1,
  "amount": 1500.00,
  "description": "Consultation fee"
}
```

## Dashboard
- `GET /api/dashboard` — summary counts.
