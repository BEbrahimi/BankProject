# Bank Management System (Java, JavaFX & JDBC)

## 📌 Overview
The **Bank Management System** is a Java-based desktop application built using **JavaFX** for the graphical user interface and **JDBC** for database connectivity.  
It simulates core banking operations and provides an interactive platform for managing customer accounts, transactions, and secure account activities.

This system is designed for learning, academic projects, portfolio building, and understanding how banking applications work behind the scenes.

---

## 🚀 Features

### 🔐 Login System
- Secure authentication for bank admin and staff.
- Prevents unauthorized access using account validation.

### 🧑‍💼 Account Management
- Create new customer accounts  
- View existing account details  
- Edit customer information  
- Delete accounts (soft or hard delete options depending on implementation)

### 💰 Transaction Handling
- Deposit money  
- Withdraw funds  
- Transfer money between accounts  
- Automatic transaction record updates  
- Validations to prevent overdrafts and invalid inputs  

### 📊 Balance Inquiry
- Check the current available balance  
- View account summary

### 🔑 Change PIN
- Customers can securely change their ATM/account PIN  
- PIN encrypted or stored securely (recommended)

### 📄 E-Statement
- Generate transactions report for a specific period  
- View all account activities  
- Option to download or save as PDF/text file (depending on your implementation)

---

## 🗂 Technologies Used

| Component | Technology |
|----------|------------|
| Programming Language | Java |
| GUI Toolkit | JavaFX , CSS |
| Database | MySQL (via JDBC) |
| Build Tool | IntelliJ  |
| Connectivity | JDBC Driver |

---

## 📦 Prerequisites

Before running the project, ensure you have:

- **Java JDK 8 or above**
- **MySQL Database** installed  
- **JDBC Connector JAR** (added to project libraries)
- Basic understanding of:  
  - Java OOP  
  - Java Swing UI 
  - JavaFX 
  - MySQL queries  
  - JDBC database operations  

---

## 🛠 How to Run the Project

### 1️⃣ Clone the repository
```bash
git clone https://github.com/YourRepo/BankManagementSystem.git
cd BankManagementSystem
