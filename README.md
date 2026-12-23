# 🛡️ FileSentinel – Detect. Monitor. Protect.

**A Java-based File Integrity Monitoring System**

[![Live Website](https://img.shields.io/badge/Live-FileSentinel-success)](https://filesentinel.onrender.com)
[![Java](https://img.shields.io/badge/Java-27-orange)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-brightgreen)](https://spring.io/projects/spring-boot)
[![Database](https://img.shields.io/badge/Database-MySQL%20Compatible-blue)](https://www.mysql.com/)
[![Deployment](https://img.shields.io/badge/Deployed%20on-Render-purple)](https://render.com/)

## 🌐 Live Demo

**Website:** https://filesentinel.onrender.com

**GitHub Repository:** https://github.com/AKSHITHA-2109/FileSentinel

---

## 📌 About the Project

FileSentinel is a Java-based web application designed to monitor file integrity and detect unauthorized modifications using **SHA-256 cryptographic hashing**.

The application allows users to register, log in, upload important files, establish their original hash values, and scan files to identify unexpected changes.

FileSentinel provides a simple dashboard to manage monitored files and view scan results.

## ✨ Features

- **User Authentication:** Secure user registration and login.
- **SHA-256 Hashing:** Generates unique cryptographic hashes for uploaded files.
- **File Monitoring:** Upload and register files for integrity monitoring.
- **Change Detection:** Compares current file hashes against saved baseline hashes.
- **File Scanning:** Scan registered files to check their integrity.
- **Scan History:** Maintains records of previous file scans.
- **Dashboard:** Displays file monitoring statistics and scan results.
- **Cloud Deployment:** Accessible online through Render.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 27 | Backend programming |
| Spring Boot | Backend framework |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL / TiDB Cloud | Database |
| Thymeleaf | Dynamic HTML rendering |
| HTML5 | Page structure |
| CSS3 | Styling |
| JavaScript | Client-side functionality |
| Maven | Build management |
| Docker | Containerization |
| Git & GitHub | Version control |
| Render | Application hosting |

## ⚙️ How It Works

1. **Register and Login:** Users create an account and securely access the application.
2. **Upload Files:** Users upload files they want to monitor.
3. **Generate Baseline:** FileSentinel calculates and stores the original SHA-256 hash.
4. **Scan Files:** Users initiate a scan of their registered files.
5. **Compare Hashes:** The application compares the current hash with the original hash.
6. **Detect Changes:** If the hashes differ, the file is marked as modified.
7. **View Results:** Users can view scan results and history through the dashboard.

## 🏗️ Project Architecture

```text
FileSentinel/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/filesentinel/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   └── js/
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── Dockerfile
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md
```

## 🚀 Run Locally

### Prerequisites

- Java 27
- Maven
- MySQL Server 8.0 or compatible database
- Git
- IDE such as Visual Studio Code

### 1. Clone the Repository

```bash
git clone https://github.com/AKSHITHA-2109/FileSentinel.git
```

### 2. Navigate to the Project

```bash
cd FileSentinel
```

### 3. Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE filesentinel;
```

### 4. Configure Database Credentials

Create or update `src/main/resources/application.properties`:

```properties
spring.application.name=FileSentinel

spring.datasource.url=jdbc:mysql://localhost:3306/filesentinel
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

**Important:** Never commit your actual database password or other secrets to GitHub.

### 5. Build the Project

On Windows:

```powershell
.\mvnw.cmd clean compile
```

### 6. Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

### 7. Open in Browser

```text
http://localhost:8080
```

## ☁️ Deployment

FileSentinel is deployed using:

- **GitHub:** Source code management.
- **Docker:** Application containerization.
- **Render:** Web application hosting.
- **TiDB Cloud:** MySQL-compatible cloud database.

Live application: https://filesentinel.onrender.com

## 🔮 Future Enhancements

The following features are planned for future versions:

- Automatic folder monitoring.
- Detection of newly added and deleted files.
- Scheduled file integrity scans.
- Email notifications for detected changes.
- Detailed audit logs and reports.
- File recovery functionality.

## 🎯 Project Objective

The main objective of FileSentinel is to demonstrate how cryptographic hashing can be used to monitor file integrity and identify unauthorized modifications through a web-based application.

## 👩‍💻 Author

**Akshitha**

GitHub: https://github.com/AKSHITHA-2109

---

⭐ If you find this project interesting, consider giving the repository a star!

**FileSentinel – Detect. Monitor. Protect.**
