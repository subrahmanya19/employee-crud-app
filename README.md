# Employee CRUD Application

A Spring Boot 3.4.1 application for performing CRUD operations on Employee entities.

## Features

- **Create** new employees
- **Read** employees (get all, by ID, by email, by department, by name, by salary range)
- **Update** existing employees
- **Delete** employees
- **Search** functionality with various filters
- **Validation** for employee data
- **H2 Database** for easy testing

## Technology Stack

- Java 17
- Spring Boot 3.4.1
- Spring Data JPA
- H2 Database (in-memory)
- Maven
- Spring Web
- Bean Validation

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Navigate to the project directory:
   ```bash
   cd employee-crud-app
   ```

2. Run the application:
   ```bash
   mvn spring-boot:run
   ```

3. The application will start on `http://localhost:8080`

### Database Console

- H2 Console is available at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## API Endpoints

### Employee Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| GET | `/api/employees/email/{email}` | Get employee by email |
| GET | `/api/employees/department/{department}` | Get employees by department |
| GET | `/api/employees/search/firstname?firstName={name}` | Search by first name |
| GET | `/api/employees/search/lastname?lastName={name}` | Search by last name |
| GET | `/api/employees/search/salary?minSalary={min}&maxSalary={max}` | Search by salary range |
| GET | `/api/employees/search/department-salary?department={dept}&minSalary={min}&maxSalary={max}` | Search by department and salary range |
| POST | `/api/employees` | Create new employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/exists/{id}` | Check if employee exists by ID |
| GET | `/api/employees/exists/email/{email}` | Check if employee exists by email |

### Sample Employee JSON

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "department": "Engineering",
  "salary": 75000.0,
  "phoneNumber": "555-0101"
}
```

## Sample Data

The application comes with 5 sample employees pre-loaded:
- John Doe (Engineering)
- Jane Smith (Marketing)
- Bob Johnson (Engineering)
- Alice Brown (HR)
- Charlie Wilson (Sales)

## Testing the API

You can test the API using:
- Postman
- curl commands
- Any REST client

### Example curl commands:

```bash
# Get all employees
curl http://localhost:8080/api/employees

# Get employee by ID
curl http://localhost:8080/api/employees/1

# Create new employee
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Test",
    "lastName": "User",
    "email": "test.user@example.com",
    "department": "IT",
    "salary": 60000.0,
    "phoneNumber": "555-9999"
  }'

# Update employee
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "department": "Engineering",
    "salary": 80000.0,
    "phoneNumber": "555-0101"
  }'

# Delete employee
curl -X DELETE http://localhost:8080/api/employees/1
```

## Validation

The application includes validation for:
- Required fields (firstName, lastName, email, department, salary)
- Email format validation
- Positive salary validation
- Unique email constraint

## Error Handling

The application includes proper error handling for:
- Employee not found
- Duplicate email addresses
- Validation errors
- Invalid data formats
