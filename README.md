# System Programming Toolkit

A Java-based desktop application developed to demonstrate fundamental concepts of system programming through a graphical user interface. The application brings together process management, thread management, file management, memory management, and Remote Method Invocation (RMI) in one system.

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Project Objectives](#project-objectives)
3. [Technologies Used](#technologies-used)
4. [System Modules](#system-modules)
   - [Main Menu](#1-main-menu)
   - [Process Management](#2-process-management)
   - [Thread Management](#3-thread-management)
   - [File Management](#4-file-management)
   - [Memory Management](#5-memory-management)
   - [Remote Method Invocation](#6-remote-method-invocation-rmi)
5. [Key Programming Concepts](#key-programming-concepts)
6. [Project Structure](#project-structure)
7. [Requirements](#requirements)
8. [Installation and Setup](#installation-and-setup)
9. [Learning Outcomes](#learning-outcomes)
10. [Author](#author)

---

## Project Overview

The System Programming Toolkit is a Java Swing desktop application designed to demonstrate how operating system concepts and distributed computing techniques can be implemented using Java.

The application provides different modules, each focusing on a specific area of system programming.

Users can navigate through the graphical interface to explore how processes, threads, files, memory, and remote communication work.

## Project Objectives

The main objectives of this project are:

- To understand fundamental system programming concepts.
- To demonstrate process creation and management.
- To understand multithreading and concurrent execution.
- To demonstrate file creation, reading, writing, and deletion.
- To understand basic memory management concepts.
- To implement client-server communication using Java RMI.
- To develop a desktop application using Java Swing.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| Java Swing | Development of the graphical user interface |
| Java RMI | Remote communication between client and server |
| Maven | Project building and dependency management |
| JDK 17+ | Java development environment |
| Visual Studio Code | Code development and editing |

---

# System Modules

## 1. Main Menu

The Main Menu acts as the central navigation interface of the application.

It provides access to all the system programming modules. Each button opens a specific module, allowing users to explore the different functionalities of the toolkit.

**Main functionalities:**
- Provides a central navigation interface.
- Allows users to access different modules.
- Organizes the application's features in one place.

### Screenshot

![Main Menu](<screenshots/main menu.png>)

---

## 2. Process Management

The Process Management module demonstrates the basic concepts of operating system processes.

A process is a program that is currently being executed by the operating system.

This module provides an interface for exploring process-related operations.

**Key concepts demonstrated:**
- Process creation.
- Process execution.
- Process identification.
- Process management.

### Screenshot

![Process Management](screenshots/process-management.png)

---

## 3. Thread Management

The Thread Management module demonstrates multithreading in Java.

A thread is a lightweight unit of execution within a process. Java allows multiple threads to run concurrently, enabling applications to perform different tasks without depending on a single execution path.

**Key concepts demonstrated:**
- Thread creation.
- Thread execution.
- Concurrent processing.
- Thread lifecycle.
- Thread synchronization concepts.

### Screenshot

*Add the Thread Management screenshot here after capturing it.*

Expected screenshot filename: `thread-management.png`

---

## 4. File Management

The File Management module demonstrates how Java handles files and directories.

It provides functionality for performing common file operations through the graphical interface.

**Key functionalities:**
- Creating files.
- Reading file contents.
- Writing information to files.
- Deleting files.
- Working with file paths.

This module demonstrates how applications interact with the file system.

### Screenshot

![File Management](<screenshots/file management.png>)

---

## 5. Memory Management

The Memory Management module introduces the concept of memory allocation and memory usage in computer systems.

Memory management is an important operating system function responsible for managing the computer's memory resources.

**Key concepts demonstrated:**
- Memory allocation.
- Memory usage.
- Memory management concepts.
- Understanding available and allocated memory.

### Screenshot

![Memory Management](<screenshots/memory management.png>)

---

## 6. Remote Method Invocation (RMI)

The RMI module demonstrates how Java applications can communicate across different processes using Remote Method Invocation.

Java RMI allows an object running in one Java Virtual Machine (JVM) to invoke methods on an object running in another JVM.

For this project, a simple banking simulation was implemented to demonstrate communication between an RMI client and an RMI server.

### RMI Components

**1. Remote Interface**

Defines the methods that can be called remotely by the client.

**2. Remote Implementation**

Contains the actual implementation of the methods declared in the remote interface.

**3. RMI Server**

Starts the RMI registry and registers the remote banking service so that clients can access it.

**4. RMI Client**

Connects to the server, looks up the registered banking service, and invokes its remote methods.

### How RMI Works

1. The server starts the RMI registry.
2. The server registers the remote banking service.
3. The client connects to the RMI registry.
4. The client looks up the banking service.
5. The client invokes remote methods.
6. The server processes the request and returns a response.

The RMI registry uses port `1099` in this implementation.

### Screenshot

![RMI Banking System](<screenshots/RMI banking.png>)

---

# Key Programming Concepts

The project demonstrates several important programming and system programming concepts.

| Concept | Description |
|---|---|
| Object-Oriented Programming | Organizing code using classes and objects |
| Encapsulation | Combining data and methods within classes |
| Inheritance | Reusing functionality from existing classes |
| Polymorphism | Allowing methods to behave differently depending on the object |
| Abstraction | Hiding implementation details |
| Multithreading | Running multiple threads concurrently |
| File Handling | Creating, reading, writing, and deleting files |
| Process Management | Understanding program execution and processes |
| Memory Management | Understanding memory allocation and usage |
| Distributed Computing | Enabling communication between separate applications |
| Exception Handling | Managing runtime errors using exception-handling mechanisms |
| GUI Programming | Creating graphical interfaces using Java Swing |

---

# Project Structure

The project follows a modular structure to make the source code easier to understand and maintain.

```text
SystemProgrammingToolkit/
│
├── src/
│   ├── ui/
│   │   ├── MainMenu.java
│   │   ├── ProcessManagement.java
│   │   ├── ThreadManagement.java
│   │   ├── FileManagement.java
│   │   ├── MemoryManagement.java
│   │   └── RMIManagement.java
│   │
│   └── rmi/
│       ├── RMIServer.java
│       ├── RMIClient.java
│       ├── RemoteImplementation.java
│       └── RemoteInterface.java
│
├── screenshots/
│   ├── main menu.png
│   ├── process-management.png
│   ├── file management.png
│   ├── memory management.png
│   ├── RMI banking.png
│   └── thread-management.png
│
├── pom.xml
├── .gitignore
└── README.md
```

---

# Requirements

To run this project, you need:

- Java Development Kit (JDK 17 or later).
- Apache Maven.
- Visual Studio Code or another Java IDE.
- Git (optional, for version control).

---

# Installation and Setup

### 1. Clone the Repository

```bash
git clone https://github.com/ambrose-cpu/SystemProgrammingToolkit.git
```

### 2. Navigate to the Project Directory

```bash
cd SystemProgrammingToolkit
```

### 3. Check Java Installation

```bash
java -version
```

### 4. Check Maven Installation

```bash
mvn -version
```

### 5. Build the Project

```bash
mvn clean package
```

### 6. Run the Application

Open the project in your Java IDE and run the main menu class:

```text
ui.MainMenu
```

---

# Learning Outcomes

Through the development of this project, the following skills and concepts were explored:

- Understanding how operating systems manage processes.
- Implementing multithreading using Java.
- Performing file operations using Java.
- Understanding memory management concepts.
- Developing graphical desktop applications using Java Swing.
- Implementing distributed communication using Java RMI.
- Applying object-oriented programming principles.
- Organizing Java applications using packages and modular structures.
- Building and managing Java projects using Maven.

---

# Author

**Ambrose Opondo**


computing student
---

## Acknowledgement

This project was developed as part of practical learning in System Programming, with the aim of connecting theoretical concepts to practical Java implementations.
