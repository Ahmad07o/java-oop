# Java Banking Management System

A simple **Banking Management System** built using **Java OOP concepts**. This project demonstrates core object-oriented programming principles such as inheritance, encapsulation, method overriding, and class relationships by simulating basic banking operations.

## 📌 Project Overview

The system allows users to manage bank accounts and perform common banking operations such as depositing money, withdrawing money, and checking account balances.

The project currently supports different account types, including a **Current Account** with an overdraft facility.

## 🚀 Features

* Create and manage bank accounts
* Deposit money into an account
* Withdraw money with validation
* Check account balance
* Current Account support
* Overdraft facility up to Rs. 10,000
* Withdrawal restriction when overdraft limit is exceeded

## 🏦 Account Types

### BankAccount

The base class that contains common account functionality:

* Account holder information
* Account balance management
* Deposit operation
* Basic withdrawal functionality

### CurrentAccount

Extends the BankAccount class and provides additional features:

* Allows customers to withdraw beyond their available balance
* Supports overdraft up to Rs. 10,000
* Prevents withdrawals exceeding the allowed overdraft limit

## 🛠️ Technologies Used

* Java
* Object-Oriented Programming (OOP)
* IntelliJ IDEA / VS Code
* Git & GitHub

## 📂 Project Structure

```
BankManagementSystem
│
├── src
│   ├── BankAccount.java
│   ├── CurrentAccount.java
│   └── Main.java
│
└── README.md
```

## ▶️ How to Run

1. Clone the repository:

```
git clone <repository-url>
```

2. Open the project in your Java IDE.

3. Compile and run:

```
Main.java
```

## 💡 OOP Concepts Practiced

* Encapsulation
* Inheritance
* Method Overriding
* Abstraction
* Class Relationships

## 🔮 Future Improvements

* Add Transaction history
* Add Customer management
* Add Savings Account support
* Add database integration using SQL
* Convert into a Spring Boot backend application
* Add REST APIs for banking operations

## 👨‍💻 Author

Ahmad Javed

Java Backend Development Practice Project
