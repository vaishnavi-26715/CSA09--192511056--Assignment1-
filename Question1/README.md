# Question 1 – Analyse the Problem and Identify Objects

## 1. Problem Description

The Community Health-Centre Appointment and Queue Management System manages patient registration, token allocation, doctor schedules, billing and daily reports.

## 2. Inputs

- Patient details (Patient ID, name, age, contact number).
- Patient category (Regular, Senior Citizen, Emergency).
- Doctor details and specialisation.
- Appointment date and time.
- Consultation details and billing information.

## 3. Outputs

- Patient registration confirmation.
- Token number and queue position.
- Doctor appointment schedule.
- Consultation bill.
- Daily summary report.
- Emergency patient priority status.

## 4. Candidate Classes and Responsibilities

**1. Patient**
- Stores patient ID, name, age and contact details.
- Maintains patient category.

**2. Doctor**
- Stores doctor ID, name and specialisation.
- Manages doctor availability and schedules.

**3. Appointment**
- Maintains appointment details.
- Checks appointment availability.

**4. Token**
- Generates and maintains unique token numbers.
- Manages patient queue order.

**5. Billing**
- Calculates consultation fees.
- Generates patient bills.

**6. QueueManagement**
- Manages patient waiting lists.
- Handles emergency and priority patients.

**7. HealthCentre**
- Coordinates registration, appointments, doctors and billing.

## 5. Business Rules

1. Every registered patient must have a unique Patient ID.
2. Every patient must receive a unique token number.
3. A doctor cannot have two appointments at the same time.
4. Emergency patients must receive priority.
5. Senior citizens should receive priority according to centre policy.
6. Bills must be calculated according to consultation charges and applicable policies.

## 6. Assumptions

- Each patient has a unique identification number.
- Doctors have predefined consultation schedules.
- Consultation fees are fixed according to the centre's policy.
- Emergency cases are handled before regular queue patients.
- Patient information is stored securely.

## 7. Justification of Classes

Each class represents a separate entity or responsibility in the system. Patient manages patient information, Doctor manages doctor details, Appointment handles bookings, Token manages queue numbers, Billing calculates fees, and QueueManagement controls patient priority.

Separating these responsibilities makes the system easier to maintain, understand and extend.