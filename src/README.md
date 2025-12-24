
# 📚 Library Management System (Core Java – Console Application)

## 📌 Project Overview

The **Library Management System** is a **Core Java console-based application** designed using a **layered architecture** to simulate real backend development practices.
It allows managing books and members, issuing and returning books, and enforces business rules using **custom exceptions**.

This project focuses on **OOP principles, clean separation of concerns, and service-layer design**, without using databases or frameworks.

---

## 🎯 Objectives

* Understand **OOP concepts** in real-world scenarios
* Apply **layered architecture** (Controller, Service, Repository, Model)
* Practice **exception handling** in backend-style logic
* Learn **dependency injection** manually (constructor-based)
* Build confidence before moving to **Spring Boot**

---

## 🛠️ Technologies Used

* Java (Core Java)
* Collections (`ArrayList`)
* Custom Exceptions
* Console I/O (`Scanner`)

---

## 🏗️ Project Architecture

```
com.main
 └── Main.java

com.controller
 ├── BookController.java
 ├── MemberController.java
 └── LibraryController.java

com.service
 ├── BookService.java
 ├── MemberService.java
 └── LibraryService.java

com.repository
 ├── BookRepository.java
 └── MemberRepository.java

com.model
 ├── Book.java
 └── Member.java

com.exception
 ├── BookNotFoundException.java
 ├── MemberNotFoundException.java
 ├── BookNotAvailableException.java
 └── InactiveMemberException.java
```

---

## 📦 Features

### 📘 Book Management

* Add new books
* View all books
* Get book by ID
* Delete book by ID

### 👤 Member Management

* Add new members
* View all members
* Get member by ID

### 🔁 Issue & Return Books

* Issue a book to a member
* Return a book
* Enforces:

    * Book availability
    * Member active status
    * Proper error handling via exceptions

---

## ⚙️ Business Rules Implemented

* A book can be issued **only if available**
* A member can borrow **only if active**
* When a book is issued:

    * Book becomes unavailable
    * Member becomes inactive
* When a book is returned:

    * Book becomes available
    * Member becomes active
* Invalid operations throw **custom runtime exceptions**

---

## 🚨 Custom Exceptions Used

* `BookNotFoundException`
* `MemberNotFoundException`
* `BookNotAvailableException`
* `InactiveMemberException`

Exceptions are:

* Thrown in **Service layer**
* Handled in **Controller layer**
* Display meaningful messages to the user

---

## 🧠 Key Concepts Demonstrated

* Encapsulation (private fields, intent-based methods)
* Constructor-based dependency injection
* Separation of concerns
* Service-layer business logic
* Exception-driven control flow
* Console-based menu loop

---

## ▶️ How to Run the Project

1. Clone the repository
2. Open in any Java IDE (IntelliJ / Eclipse)
3. Run `Main.java`
4. Use the menu-driven console to interact with the system

---

## 🚀 Future Enhancements

* File handling / database integration (JDBC)
* Track which member borrowed which book
* Add issue history
* Upgrade to Spring Boot REST API
* Add authentication and roles

---

## 🧪 Learning Outcome

This project helped me:

* Think like a backend developer
* Design clean Java applications
* Prepare for **Spring Boot and real-world backend systems**
* Gain confidence in Core Java fundamentals

---

## 👨‍💻 Author

[BARMA DURGA RAVALIKA]

Core Java | Backend Development Learner

---

