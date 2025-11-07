# 💼 Employee Payroll Management System

<div align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-007396?style=for-the-badge&logo=java&logoColor=white)

**A comprehensive payroll automation system demonstrating core OOP principles**

[Features](#-features) • [Installation](#-installation) • [Usage](#-usage) • [Architecture](#-architecture)

</div>

---

## 🌟 Overview

A **production-ready** Java application that automates employee payroll management with a focus on clean code architecture and Object-Oriented Design. Built with Java Swing GUI and MySQL database integration, this system handles salary calculations, employee records, and data persistence efficiently.

### 🎯 What Makes This Special?

```
✓ Clean MVC Architecture        ✓ Multithreading Support
✓ Custom Exception Handling     ✓ File & Database Persistence  
✓ Interactive GUI Interface     ✓ Auto-increment ID Generation
✓ OOP Best Practices            ✓ Production-ready Code
```

---

## ✨ Features

<table>
<tr>
<td width="50%">

### 👥 Employee Management
- Add permanent & contract employees
- Auto-generated unique employee IDs
- Comprehensive employee profiles
- Role-based salary structures

</td>
<td width="50%">

### 💰 Payroll Processing
- Dynamic salary calculations
- Bonus & allowance management
- Tax deduction support
- Automated payroll generation

</td>
</tr>
<tr>
<td width="50%">

### 💾 Data Persistence
- MySQL database integration
- File-based backup system
- JDBC connectivity
- Transaction management

</td>
<td width="50%">

### 🖥️ User Interface
- Intuitive Swing GUI
- Real-time validation
- Error handling dialogs
- Responsive design

</td>
</tr>
</table>

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────┐
│              Presentation Layer             │
│         (PayrollGUI - Swing UI)             │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│            Application Layer                │
│    (MainApp, PayrollProcessor Thread)       │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│              Business Layer                 │
│  (Employee Models - Abstract & Concrete)    │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│            Data Access Layer                │
│  (DatabaseConnector, PayrollFileHandler)    │
└─────────────────────────────────────────────┘
```

### 📁 Project Structure

```
oops_miniproject/
│
├── 📚 lib/
│   └── mysql-connector-j-9.5.0.jar
│
├── 🔧 src/main/
│   ├── app/
│   │   └── MainApp.java                 # Entry point
│   ├── db/
│   │   └── DatabaseConnector.java       # JDBC operations
│   ├── model/
│   │   ├── Employee.java                # Abstract base class
│   │   ├── PermanentEmployee.java       # Inheritance demo
│   │   └── ContractEmployee.java        # Polymorphism demo
│   ├── threads/
│   │   └── PayrollProcessor.java        # Concurrent processing
│   ├── ui/
│   │   └── PayrollGUI.java              # Swing interface
│   └── utils/
│       ├── DataStore.java               # In-memory cache
│       ├── InvalidInputException.java   # Custom exception
│       └── PayrollFileHandler.java      # File I/O
│
└── 📄 payroll.dat                        # Persistent storage
```

---

## 🛠️ Tech Stack

<table>
<tr>
<td align="center" width="25%">
<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/java/java-original.svg" width="48" height="48" alt="Java" />
<br><strong>Java SE 17+</strong>
<br><sub>Core Language</sub>
</td>
<td align="center" width="25%">
<img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/mysql/mysql-original.svg" width="48" height="48" alt="MySQL" />
<br><strong>MySQL 8.0</strong>
<br><sub>Database</sub>
</td>
<td align="center" width="25%">
<img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg" width="48" height="48" alt="Swing" />
<br><strong>Java Swing</strong>
<br><sub>GUI Framework</sub>
</td>
<td align="center" width="25%">
<img src="https://www.vectorlogo.zone/logos/git-scm/git-scm-icon.svg" width="48" height="48" alt="Git" />
<br><strong>Git</strong>
<br><sub>Version Control</sub>
</td>
</tr>
</table>

---

## 🚀 Installation

### Prerequisites

Before you begin, ensure you have:

- ☕ **Java JDK 17** or later installed
- 🐬 **MySQL Server** 8.0+ running
- 📦 **MySQL JDBC Connector** (included in `lib/`)
- 🔧 **Git** for version control

### Quick Start

**1️⃣ Clone the Repository**

```bash
git clone https://github.com/AkasK09/oops_miniproject.git
cd oops_miniproject
```

**2️⃣ Setup MySQL Database**

```sql
CREATE DATABASE payroll_db;
USE payroll_db;

CREATE TABLE employee_payroll (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    salary DOUBLE NOT NULL,
    employee_type VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**3️⃣ Configure Database Connection**

Edit `src/main/db/DatabaseConnector.java`:

```java
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/payroll_db", 
    "root",              // Your MySQL username
    "your_password"      // Your MySQL password
);
```

**4️⃣ Compile the Project**

```bash
# Windows
javac -cp "lib/mysql-connector-j-9.5.0.jar;src" src/main/app/MainApp.java

# Linux/Mac
javac -cp "lib/mysql-connector-j-9.5.0.jar:src" src/main/app/MainApp.java
```

**5️⃣ Run the Application**

```bash
# Console Version
java -cp "lib/mysql-connector-j-9.5.0.jar;src" main.app.MainApp

# GUI Version (Recommended)
java -cp "lib/mysql-connector-j-9.5.0.jar;src" main.ui.PayrollGUI
```

---

## 💻 Usage

### Console Mode

```java
// Example: Creating and processing payroll
Employee emp1 = new PermanentEmployee("Akash", 30000, 5000);
Employee emp2 = new ContractEmployee("Ravi", 15000, 140);

System.out.println("Payroll: " + emp1.calculateSalary());
// Output: Payroll generated for Akash: 35000.0
```

### GUI Mode

1. **Launch** the application using the GUI command
2. **Enter** employee details (Name, Basic Pay, Bonus/Hours)
3. **Select** employee type (Permanent/Contract)
4. **Click** "Generate Payroll"
5. **View** confirmation message and database entry

<div align="center">

```
┌─────────────────────────────────┐
│   Employee Payroll System       │
├─────────────────────────────────┤
│ Name:     [____________]        │
│ Basic:    [____________]        │
│ Bonus:    [____________]        │
│ Type:     [▼ Permanent]         │
│                                 │
│      [Generate Payroll]         │
└─────────────────────────────────┘
```

</div>

---

## 🧠 OOP Concepts Demonstrated

<table>
<tr>
<th width="25%">Concept</th>
<th width="75%">Implementation</th>
</tr>
<tr>
<td><strong>🔒 Encapsulation</strong></td>
<td>Private fields with public getters/setters in <code>Employee</code> class</td>
</tr>
<tr>
<td><strong>🧬 Inheritance</strong></td>
<td><code>PermanentEmployee</code> and <code>ContractEmployee</code> extend <code>Employee</code></td>
</tr>
<tr>
<td><strong>🎭 Polymorphism</strong></td>
<td>Overridden <code>calculateSalary()</code> method with different implementations</td>
</tr>
<tr>
<td><strong>🎨 Abstraction</strong></td>
<td><code>Employee</code> as abstract base class with abstract methods</td>
</tr>
<tr>
<td><strong>⚠️ Exception Handling</strong></td>
<td>Custom <code>InvalidInputException</code> for validation errors</td>
</tr>
<tr>
<td><strong>🧵 Multithreading</strong></td>
<td><code>PayrollProcessor</code> thread for concurrent data processing</td>
</tr>
<tr>
<td><strong>📂 File I/O</strong></td>
<td><code>PayrollFileHandler</code> for serialization and persistence</td>
</tr>
<tr>
<td><strong>🗄️ JDBC</strong></td>
<td><code>DatabaseConnector</code> for MySQL operations</td>
</tr>
</table>

---

## 📊 Sample Output

### Console Output
```
╔════════════════════════════════════════╗
║    PAYROLL GENERATION SUMMARY          ║
╠════════════════════════════════════════╣
║ ✓ Payroll generated for Akash: ₹35000 ║
║ ✓ Payroll generated for Ravi: ₹21000  ║
║ ✓ Data saved to payroll.dat            ║
║ ✓ Records saved to MySQL database      ║
╠════════════════════════════════════════╣
║ Status: All operations completed! ✓    ║
╚════════════════════════════════════════╝
```

### Database View
```sql
mysql> SELECT * FROM employee_payroll;
+----+--------+---------+---------------+---------------------+
| id | name   | salary  | employee_type | created_at          |
+----+--------+---------+---------------+---------------------+
|  1 | Akash  | 35000.0 | Permanent     | 2025-11-07 10:30:00 |
|  2 | Ravi   | 21000.0 | Contract      | 2025-11-07 10:30:05 |
+----+--------+---------+---------------+---------------------+
```

---

## 🎯 Roadmap

- [ ] 🔐 Admin authentication system
- [ ] 📝 CRUD operations for employees
- [ ] 📊 Monthly payroll reports with charts
- [ ] 💾 Export to CSV/PDF functionality
- [ ] 🌐 REST API with Spring Boot
- [ ] 📱 Mobile app integration
- [ ] 🔔 Email notification system
- [ ] 📈 Analytics dashboard

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. 🍴 Fork the repository
2. 🔨 Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. ✍️ Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. 📤 Push to the branch (`git push origin feature/AmazingFeature`)
5. 🎉 Open a Pull Request

---

## 👨‍💻 Author

<div align="center">

### Akash K

🎓 **B.Tech in Artificial Intelligence & Data Science**  
🏫 Rajalakshmi Institute of Technology  
📍 Tamil Nadu

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/akash-k-a12842327/)
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/AkasK09)
[![Email](https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:akash9091k.akash@gmail.com)

</div>

---

## 📄 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

```
MIT License - Free to use, modify, and distribute
Perfect for educational and commercial purposes
```

---

## ⭐ Show Your Support

If this project helped you learn OOP concepts or build something cool:

- ⭐ **Star** this repository
- 🍴 **Fork** it for your own projects
- 📢 **Share** it with fellow developers
- 💬 **Open issues** for suggestions

<div align="center">

### Made with ❤️ and ☕ by Akash K

**Happy Coding! 🚀**

</div>

---

<div align="center">
<sub>Last updated: November 2025 • Version 1.0.0</sub>
</div>
