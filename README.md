# 🏥 Smart Hospital Management System

A full-stack **Hospital Management System** built using **Spring Boot and Thymeleaf** that allows patients to book appointments, doctors to manage consultations and prescriptions, and administrators to control the entire system with secure role-based access.

---

## 🚀 Project Overview

The **Smart Hospital Management System** is designed to streamline hospital operations by managing patients, doctors, appointments, and prescriptions in a centralized system.

It follows a **role-based architecture**:

* 👤 **Patient** – Book and view appointments
* 👨‍⚕️ **Doctor** – View appointments and provide prescriptions
* 🛠️ **Admin** – Manage doctors, patients, and system data

The application ensures **secure authentication**, **clean architecture**, and **exception handling** for robust performance.

---

## 🛠️ Tech Stack

* **Backend:** Spring Boot
* **Frontend:** Thymeleaf, HTML, CSS
* **Language:** Java
* **Database:** MySQL
* **ORM:** Hibernate (JPA)
* **Security:** Spring Security
* **Build Tool:** Maven

---

## ✨ Features

### 👤 Patient Module

* Register & Login
* Book Appointments
* View Appointment History

### 👨‍⚕️ Doctor Module

* View Assigned Appointments
* Add Prescriptions for Patients

### 🛠️ Admin Module

* Manage Patients (Create, Update, Delete)
* Manage Doctors (Create, Update, Delete)
* View All Appointments
* View Patient Prescriptions

---

## 🔐 Security

* Role-Based Authentication (**Admin / Doctor / Patient**)
* Secure Login System using Spring Security
* Protected Endpoints based on Roles
* Password Encryption

---

## ⚠️ Exception Handling

* Global Exception Handling using @ControllerAdvice
* Custom Exception Classes
* User-friendly error messages
* Input validation

---

## 📂 Project Structure


src/main/java/com/example/hospital
│
├── controller        # Handles HTTP Requests
├── service           # Business Logic Layer
├── repository        # JPA Repositories
├── model             # Entity Classes
├── config            # Security Configuration
└── exception         # Exception Handling
 

src/main/resources
│
├── templates         # Thymeleaf HTML files
├── static            # CSS, JS files
└── application.properties



## ⚙️ Installation & Setup

### 1️⃣ Clone the Repository


git clone https://github.com/koteswarvasa/smart-hospital-management-system.git
cd smart-hospital-management-system

### 2️⃣ Configure Database

Update application.properties:


spring.application.name=hospital-management-system

server.port=9999

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password = root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.thymeleaf.cache=false




### 3️⃣ Run the Application


localhost:9999/




## 🔄 Application Workflow

1. Patient registers and logs in
2. Patient books an appointment with a doctor
3. Doctor logs in and views assigned appointments
4. Doctor provides prescription for the patient
5. Admin manages doctors, patients, and monitors the system



## 📸 Screenshots (Optional)

> Add screenshots here for better presentation (Login Page, Dashboard, Appointment Page, etc.)



## 🚧 Future Enhancements

* 📧 Email Notifications
* 📅 Appointment Scheduling Calendar
* 📁 Medical Reports Upload
* 📊 Admin Dashboard Analytics
* 🌐 REST API version with Swagger
* 🔐 JWT Authentication


## 💡 Why This Project?

This project demonstrates:

* Real-world application design
* Role-based system implementation
* Secure authentication using Spring Security
* MVC architecture with clean code practices
* End-to-end workflow handling



## 👨‍💻 Author

**Koteswar Vasa**
GitHub: https://github.com/koteswarvasa


## ⭐ Support

If you found this project useful:

* ⭐ Star this repository
* 🍴 Fork it
* 📢 Share with others

## 📌 License

This project is open-source and available under the **MIT License**.
