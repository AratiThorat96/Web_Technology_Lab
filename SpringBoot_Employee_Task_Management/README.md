# Employee Task Management System

A full-stack Spring Boot-based Employee Task Management System built with Java, Spring Boot, Spring Data JPA, MySQL, and Thymeleaf.

## Features

### Admin Features
- Add, update, delete employees
- View all employees
- Create and manage tasks
- Assign tasks to employees
- Set task priority (High, Medium, Low)
- Set task deadlines
- Track task status
- View dashboard with statistics

### Employee Features
- Login to the system
- View assigned tasks
- Update task status (Pending → In Progress → Completed)
- View pending and completed tasks

## Technology Stack

- **Backend**: Spring Boot 3.1.0, Java 17
- **Database**: MySQL 8.0
- **ORM**: Spring Data JPA, Hibernate
- **Security**: Spring Security
- **Frontend**: Thymeleaf, Bootstrap 5, Font Awesome
- **Build Tool**: Maven

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/employeetaskmanagement/
│   │       ├── EmployeeTaskManagementApplication.java
│   │       ├── config/
│   │       │   ├── CustomUserDetailsService.java
│   │       │   └── WebSecurityConfig.java
│   │       ├── controller/
│   │       │   ├── AuthController.java
│   │       │   ├── DashboardController.java
│   │       │   ├── EmployeeController.java
│   │       │   └── TaskController.java
│   │       ├── entity/
│   │       │   ├── Employee.java
│   │       │   └── Task.java
│   │       ├── repository/
│   │       │   ├── EmployeeRepository.java
│   │       │   └── TaskRepository.java
│   │       └── service/
│   │           ├── CustomUserDetailsService.java
│   │           ├── EmployeeService.java
│   │           └── TaskService.java
│   └── resources/
│       ├── application.properties
│       ├── schema.sql
│       └── templates/
│           ├── add-employee.html
│           ├── add-task.html
│           ├── dashboard.html
│           ├── employees.html
│           ├── login.html
│           ├── my-tasks.html
│           └── tasks.html
└── test/
    └── java/
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd employee-task-management
```

### 2. Database Setup
1. Install MySQL and start the service
2. Create a database named `employee_task_db`:
```sql
CREATE DATABASE employee_task_db;
```
3. Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 3. Build the Project
```bash
mvn clean install
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Default Users

### Admin User
- **Email**: admin@example.com
- **Password**: password

### Sample Employee
- **Email**: john@example.com
- **Password**: password

## API Endpoints

### REST APIs
- `GET /admin/employees/api` - Get all employees (JSON)
- `GET /admin/employees/api/{id}` - Get employee by ID (JSON)
- `GET /tasks/api` - Get all tasks (JSON)
- `GET /tasks/api/{id}` - Get task by ID (JSON)
- `POST /tasks/api/{id}/status` - Update task status (JSON)

### Web Pages
- `GET /login` - Login page
- `GET /dashboard` - Dashboard
- `GET /admin/employees` - Employee management (Admin only)
- `GET /tasks` - Task management (Admin only)
- `GET /tasks/my-tasks` - My tasks (Employee/Admin)

## Database Schema

### Employee Table
```sql
CREATE TABLE employee (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    department VARCHAR(255),
    role VARCHAR(50) NOT NULL
);
```

### Task Table
```sql
CREATE TABLE task (
    task_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority ENUM('HIGH', 'MEDIUM', 'LOW') NOT NULL,
    deadline DATE,
    status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED') NOT NULL,
    employee_id BIGINT,
    FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE SET NULL
);
```

## Sample Data

The application includes sample data that will be inserted automatically when the application starts for the first time.

## Security

- Spring Security is configured with form-based authentication
- Passwords are encrypted using BCrypt
- Role-based access control (ADMIN, EMPLOYEE)
- CSRF protection disabled for simplicity (enable in production)

## Development Notes

- The application uses JPA auto DDL with `update` strategy
- Thymeleaf templates are cached in development mode
- Logging is configured for DEBUG level
- Validation is implemented using Bean Validation

## Future Enhancements

- Email notifications for task assignments
- File attachments for tasks
- Task comments and history
- Advanced reporting and analytics
- REST API documentation with Swagger
- Unit and integration tests
- Docker containerization

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.