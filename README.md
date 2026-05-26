# 📚 Student Result Management System

A **RESTful CRUD API** built with **Spring Boot**, **Spring Data JPA**, **Hibernate ORM**, and **MySQL** to manage student records, subjects, marks entry, result calculation, and report generation.

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| ORM | Spring Data JPA + Hibernate |
| Database | MySQL 8 |
| Build Tool | Maven |
| API Testing | Postman |
| Validation | Spring Boot Validation |

---

## 📁 Project Structure

```
src/main/java/com/pratik/studentresult/
├── StudentResultManagementApplication.java
├── entity/
│   ├── Student.java          # @OneToMany → Results
│   ├── Subject.java          # @OneToMany → Results
│   └── Result.java           # @ManyToOne → Student, Subject
├── repository/
│   ├── StudentRepository.java
│   ├── SubjectRepository.java
│   └── ResultRepository.java
├── service/
│   ├── StudentService.java
│   ├── SubjectService.java
│   └── ResultService.java
├── controller/
│   ├── StudentController.java
│   ├── SubjectController.java
│   └── ResultController.java
├── dto/
│   ├── StudentRequest.java / StudentResponse.java
│   ├── SubjectRequest.java  / SubjectResponse.java
│   ├── ResultRequest.java   / ResultResponse.java
│   ├── ReportResponse.java
│   └── ErrorResponse.java
└── exception/
    ├── ResourceNotFoundException.java
    ├── DuplicateResourceException.java
    └── GlobalExceptionHandler.java     # @ControllerAdvice
```

---

## ⚙️ Setup & Run

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.8+

### 1. Clone the repository
```bash
git clone https://github.com/pratikghurde/student-result-management.git
cd student-result-management
```

### 2. Configure MySQL
Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_result_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=yourpassword
```

### 3. Run the application
```bash
mvn spring-boot:run
```
Server starts at: `http://localhost:8080`

---

## 🔗 API Endpoints

### 👨‍🎓 Students

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/students` | Enroll new student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| GET | `/api/students/roll/{rollNumber}` | Get by roll number |
| GET | `/api/students/department/{dept}` | Filter by department |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

### 📖 Subjects

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/subjects` | Add new subject |
| GET | `/api/subjects` | Get all subjects |
| GET | `/api/subjects/{id}` | Get subject by ID |
| PUT | `/api/subjects/{id}` | Update subject |
| DELETE | `/api/subjects/{id}` | Delete subject |

### 📝 Results

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/results` | Enter marks |
| GET | `/api/results` | Get all results |
| GET | `/api/results/student/{studentId}` | Results by student |
| GET | `/api/results/roll/{rollNumber}` | Results by roll number |
| PUT | `/api/results/{id}/marks?newMarks=85` | Update marks |
| DELETE | `/api/results/{id}` | Delete result |
| GET | `/api/results/report/{studentId}?examYear=2024` | 📊 Full report |

---

## 📬 Sample Postman Requests

### Enroll Student
```json
POST /api/students
{
  "name": "Pratik Ghurde",
  "email": "pratikghurde2008@gmail.com",
  "rollNumber": "CSE-2023-001",
  "department": "Computer Science",
  "semester": 6
}
```

### Add Subject
```json
POST /api/subjects
{
  "name": "Data Structures",
  "subjectCode": "CS301",
  "totalMarks": 100,
  "passingMarks": 40
}
```

### Enter Marks
```json
POST /api/results
{
  "studentId": 1,
  "subjectId": 1,
  "marksObtained": 87,
  "examYear": "2024"
}
```

### Sample Report Response
```json
GET /api/results/report/1?examYear=2024

{
  "studentName": "Pratik Ghurde",
  "rollNumber": "CSE-2023-001",
  "department": "Computer Science",
  "semester": 6,
  "examYear": "2024",
  "totalMarksObtained": 435,
  "totalPossibleMarks": 500,
  "percentage": 87.0,
  "overallResult": "PASS",
  "subjectResults": [...]
}
```

---

## 🗄️ JPA Relationships

```
Student  ──(1)────(*)──  Result  ──(*)────(1)──  Subject
```

- `Student` @OneToMany → `Result` (a student has many results)
- `Subject` @OneToMany → `Result` (a subject appears in many results)
- `Result` @ManyToOne → `Student` and `Subject`

---

## 🧠 Key Concepts Used

- ✅ **Spring Boot MVC** — Controller → Service → Repository layered architecture
- ✅ **Spring Data JPA** — Repository pattern with custom query methods
- ✅ **Hibernate ORM** — Entity mapping with `@OneToMany`, `@ManyToOne`
- ✅ **@ControllerAdvice** — Global exception handling with clean error DTOs
- ✅ **Bean Validation** — `@Valid`, `@NotBlank`, `@Email`, `@Min`, `@Max`
- ✅ **@PrePersist / @PreUpdate** — Auto grade & status calculation
- ✅ **Lombok** — Reduces boilerplate (`@Builder`, `@Getter`, `@Setter`)

---

## 👨‍💻 Author

**Pratik Ghurde**  
[GitHub](https://github.com/pratikghurde) | [LinkedIn](https://linkedin.com/in/pratik-ghurde-7bb041245)
