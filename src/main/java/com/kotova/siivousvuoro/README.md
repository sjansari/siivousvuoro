# SiivousVuoro

## Project Overview
SiivousVuoro is a shift management application designed for cleaning companies.

The application helps managers manage employees and work shifts through a simple web interface.

## Technologies Used
- Java 25
- Spring Boot
- Spring Data JPA
- H2 Database
- HTML
- CSS
- JavaScript
- Maven

## Main Features
- Add and view employees
- Create new shifts
- Assign employees to shifts
- Edit and delete shifts
- Unassign employees from shifts
- Search shifts by employee or location
- View shift statistics
- Persistent database storage

## How to Run
1. Install Java 25 and Maven.
2. Open the project folder in a terminal.
3. Run:

   `mvn spring-boot:run`

4. Open your browser at:

   `http://localhost:8080`

## Database
The application uses an H2 file-based database for persistent storage.

## Online Demo

The application is deployed on Render and can be accessed through the public demo link.

Sample employees and shifts are included for demonstration purposes. All sample data is fictional.

## Testing

The following workflow was tested:

1. Assign an employee to a shift.
2. Delete the employee.
3. Verify that the shift remains and becomes unassigned.
4. Edit the shift and assign it to another employee.

## Deployment

- Hosting: Render
- Containerization: Docker
- Database: H2 in-memory database for the demo environment.
