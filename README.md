# 🚚 Białystok Logistics System - Phase 2

A robust, multi-modal management system designed for logistics operations. This project explores the principles of **Human-Computer Interaction (HCI)** by providing a seamless transition between a Graphical User Interface (GUI) and a Textual User Interface (TUI), all powered by a centralized **SQLite** database.

---

## 🌟 Overview

This is the second phase of the Białystok Logistics System. The project evolved from a simple CSV-based file management system to a fully relational database architecture. The focus was to maintain data integrity across different interaction modes while ensuring a user-friendly experience in both terminal and windowed environments.

---

## 🌟 Features

* **Dual-Mode Interface**: Seamlessly switch between a modern **Swing GUI** and a classic **Lanterna TUI** without losing state or data.
* **Persistent Storage**: Full integration with **SQLite** using the JDBC driver for reliable data persistence.
* **MVC Architecture**: Clean separation of concerns between Models, Views, Controllers, and Data Access Objects (DAOs).
* **Real-time Synchronization**: Changes made in the GUI are instantly visible when switching to the TUI.

---

## 🛠️ Tech Stack

* **Language**: Java 17+
* **Database**: SQLite (via JDBC)
* **GUI Framework**: Java Swing
* **TUI Framework**: Lanterna 3.1.1
* **Build Tool**: Maven

---

## 🎮 Interface & Interaction (HCI Focus)

### 🖥️ Graphical Mode (GUI)

* **Tabs**: Navigate between Deliveries, Drivers, and Assignments.
* **Toggle Status**: Quickly mark deliveries as "DONE" or "PENDING".
* **Switching**: A dedicated button allows users to "Switch to TUI", handled via background threads to prevent application freezing.

### 📟 Terminal Mode (TUI)

* **[M] Mode**: Switch between Deliveries and Drivers views.
* **[N] New**: Quick input form to add new data.
* **[D] Toggle**: Mark the selected delivery as "DONE".
* **[G] GUI**: Instantly close the terminal and return to Graphical Mode.
* **[Q] Quit**: Safely exit the application.

---

## 📂 Project Structure

```text
src/main/java/com/logistics/
├── controller/    # LogisticsController (Business logic orchestration)
├── dao/           # Data Access Objects (CRUD operations via SQL)
├── database/      # DatabaseManager (SQLite connection and initialization)
├── model/         # Driver and Delivery models
└── view/          # UI components (MainGui, TuiView, and custom panels)
```

---

## 🚀 Getting Started

### Clone the repository:

```bash
git clone https://github.com/your-username/BialystokLogisticsSystem_p2.git
```

### Build with Maven:

```bash
mvn clean install
```

### Run the application:

```bash
mvn exec:java -Dexec.mainClass="com.logistics.Main"
```

---

## 📝 Database Schema

The system manages three main relational components in the `logistics.db` file:

* **Deliveries**: Stores destination addresses, weight, and status (Pending/Done).
* **Drivers**: Manages names and vehicle types.
* **Assignments**: A junction table linking drivers to specific delivery tasks.

---

## 👤 Author

**Madalena Bernardo**  
Project developed for the Human-Computer Interaction course.

Białystok, Poland (2026).

---

## ⚖️ License

This project is licensed under the MIT License.