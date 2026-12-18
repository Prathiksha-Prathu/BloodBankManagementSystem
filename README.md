# 🩸 Blood Bank Management System

## 🏥 A Backend Application for Managing Blood Donor Records

### 📌 About the Project

The Blood Bank Management System is a backend application developed using Java, Spring Boot, and MongoDB. The application is designed to manage blood donor information and maintain donor records in an organized manner.

It provides a structured approach to handling donor data through backend services and database integration.

### 🎯 Project Objectives

- To maintain blood donor information digitally.
- To organize donor records efficiently.
- To simplify donor data management.
- To implement backend development concepts using Spring Boot.
- To integrate MongoDB for database management.

### 🛠️ Technologies and Tools Used

| Technology | Purpose |
|---|---|
| ☕ Java | Backend programming language |
| 🌱 Spring Boot | Backend application framework |
| 🍃 Spring Data MongoDB | Database integration |
| 🗄️ MongoDB | NoSQL database |
| 📦 Maven | Project dependency management |
| 🔗 REST API | Backend communication |
| 💻 Visual Studio Code | Development environment |
| 🔧 Git | Version control |
| 🐙 GitHub | Source code hosting |

### ✨ Key Features

- 🩸 Blood donor record management.
- 👤 Donor information storage.
- ➕ Add donor records.
- 📋 Retrieve donor information.
- ✏️ Update donor details.
- 🗑️ Delete donor records.
- 🗄️ MongoDB database connectivity.
- ⚙️ Structured backend implementation.

### 🗄️ Database Information

Database: MongoDB

The project uses MongoDB to store and manage donor records.

The database was successfully connected and tested with 10 donor records.

### 🏗️ Project Architecture

The application follows a structured backend organization:

- Controller Layer: Handles incoming API requests.
- Service Layer: Contains application business logic.
- Repository Layer: Supports database operations.
- Model Layer: Represents donor data.

### 📂 Project Structure

BloodBankManagementSystem/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/BloodBankManagementSystem/
│       │       ├── Controller/
│       │       │   └── BloodController.java
│       │       ├── Model/
│       │       │   └── Blood.java
│       │       ├── Repository/
│       │       │   └── BloodRepo.java
│       │       └── Service/
│       │           └── BloodService.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md

### ⚙️ Installation and Execution

Prerequisites

- Java Development Kit (JDK)
- Maven
- MongoDB
- Visual Studio Code or IntelliJ IDEA

Steps to Run

1. Clone the repository

git clone https://github.com/Prathiksha-Prathu/BloodBankManagementSystem.git

2. Open the project

Open the cloned project folder in your preferred IDE.

3. Configure MongoDB

Ensure MongoDB is running and configure the database connection in the application properties file.

4. Run the application

mvn spring-boot:run

5. Test the application

Use an API testing tool to test the available backend endpoints.

### 📚 Learning Outcomes

Through this project, I gained practical experience in:

- Java backend development.
- Spring Boot application development.
- REST API implementation.
- MongoDB database integration.
- CRUD operations.
- Git and GitHub version control.
- Backend project organization.

### 🚀 Future Enhancements

- Blood group-based donor search.
- Blood availability tracking.
- Donor registration management.
- Improved validation and error handling.
- User authentication and authorization.

### 👩‍💻 Developer

### Name: Prathiksha 

### 🔗 Project Repository

"Blood Bank Management System – GitHub" (https://github.com/Prathiksha-Prathu/BloodBankManagementSystem)

---

⭐ Thank you for visiting my project!

🩸 A step towards organized blood donor management and better accessibility to donor information.
