# Chronos – Personal Calendar & Task Manager

A Java-based personal calendar and task management application designed to help users organize their schedules, manage deadlines, and track daily responsibilities.

## 1. The Problem

Managing multiple responsibilities, assignments, deadlines, and personal events can become difficult without a centralized scheduling system. Traditional to-do lists provide a way to record tasks but often lack the visual organization and scheduling features needed to manage time effectively.

The aim of Chronos is to provide a customizable personal calendar that combines task management and scheduling in one application. Users can create, organize, prioritize, and track tasks while viewing their responsibilities through a monthly calendar.

The project focuses on improving personal time management through a simple interface and locally stored data.

## 2. How It Works

Chronos uses a client-server architecture. The frontend provides the user interface, while the Java backend handles task management and data persistence.

The application works through the following process:

1. Users interact with the application through an HTML, CSS, and JavaScript interface.
2. JavaScript sends HTTP requests to the Spring Boot backend using the Fetch API.
3. The backend receives requests through REST API endpoints and processes task operations.
4. The Task class represents individual tasks, including their title, description, scheduled date, deadline, completion status, and priority.
5. TaskStorage manages the application's task collection and saves changes to a local JSON file.
6. When the application starts, existing tasks are loaded from the JSON file.
7. Updated task information is returned to the frontend and displayed in the dashboard or calendar.

### System Architecture

![Chronos System Architecture](docs/system-diagram.svg)

### Main Components

| Component | Responsibility |
|---|---|
| HTML | Provides the structure of the application interface. |
| CSS | Controls the layout, styling, and responsive design. |
| JavaScript | Handles user interactions, calendar calculations, and communication with the backend. |
| ChronosApplication | Entry point that starts the Spring Boot application. |
| Task | Defines the attributes and structure of individual tasks. |
| TaskController | Handles HTTP requests and task management operations. |
| TaskStorage | Loads and saves task information using JSON. |
| tasks.json | Stores task data locally between application sessions. |

### Task Management

Each task contains the following attributes:

- **Task ID:** A unique identifier generated using UUID.
- **Title:** The name of the task.
- **Description:** Additional information about the task.
- **Scheduled Date:** The date on which the user plans to complete the task.
- **Deadline:** The final date by which the task should be completed.
- **Completion Status:** Indicates whether the task is completed.
- **Priority:** Indicates the importance of the task (Low, Medium, or High).

The application supports the four main CRUD operations:

- Create: Add new tasks.
- Read: Retrieve and display existing tasks.
- Update: Modify task information or completion status.
- Delete: Remove tasks.

### Calendar Functionality

The monthly calendar organizes tasks according to their scheduled dates. Users can navigate between months, select individual dates, and view associated tasks.

The calendar also highlights the current date to help users identify their position in the schedule.

### Task Templates

Chronos includes predefined task templates to simplify task creation:

- **Test:** High priority, with a predefined study description.
- **Homework:** Medium priority, with a predefined homework description.
- **Birthday:** Low priority, with a predefined reminder description.

Templates automatically populate the task form, while allowing users to customize the information before saving.

### Video Walkthrough
https://drive.google.com/file/d/1UX4mUzEZ6NyyCpITYmIyhJB43l0IwkC3/view?usp=sharing

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Main programming language and application logic. |
| Spring Boot 3.5.7 | Backend application framework. |
| Spring Web | REST API development and HTTP request handling. |
| HTML5 | Frontend structure. |
| CSS3 | Frontend styling and responsive layout. |
| JavaScript | Frontend interactions and API communication. |
| Jackson | JSON serialization and deserialization. |
| Java `java.time` | Date management using LocalDate. |
| JSON | Local task data storage. |
| Maven | Dependency management and application building. |
| Git | Version control. |
| GitHub | Remote repository and project management. |
| WSL / Ubuntu | Development environment. |

## 4. Setup Instructions

Follow these instructions to download and run Chronos on a new machine.

### Prerequisites

Install the following tools:

1. **Java Development Kit 21 (JDK 21)** – Required to compile and run the application.
2. **Apache Maven** – Required to manage dependencies and build the project.
3. **Git** – Required to clone the repository.
4. **A web browser** – Required to access the application.

For Ubuntu or WSL, these tools can be installed using:

```bash
sudo apt update
sudo apt install openjdk-21-jdk maven git -y
```

Verify the installations:

```bash
java -version
javac -version
mvn -version
git --version
```

### Step 1: Clone the repository

Open a terminal and navigate to the directory where you want to store the project.

```bash
git clone https://github.com/YOUR_USERNAME/Chronos.git
```

Replace `YOUR_USERNAME` with the GitHub account containing the repository.

Navigate into the project directory:

```bash
cd Chronos
```

### Step 2: Build the application

Run Maven to compile the Java code and download the required dependencies:

```bash
mvn clean package
```

This command builds the application and checks for compilation errors.

### Step 3: Run the application

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

Once the application starts successfully, the backend will be available on port 8080 by default.

### Step 4: Access Chronos

Open a web browser and navigate to:

```text
http://localhost:8081
```

The Chronos dashboard should appear.

### Step 5: Data storage

Chronos stores task information in:

```text
data/tasks.json
```

The file is automatically created when the application starts if it does not already exist.

Task information is saved whenever tasks are created, updated, or deleted. Existing tasks are loaded again when the application restarts.

The JSON file is stored locally on the machine running Chronos.

## 5. Example Usage

### Creating a Task

A user can create a task through the dashboard by entering its information.

**Example input:**

```json
{
    "title": "Complete Math Homework",
    "description": "Finish exercises 1-10",
    "scheduledDate": "2026-12-05",
    "deadline": "2026-12-07",
    "priority": "High",
    "completed": false
}
```

The frontend sends this information to the backend through a POST request:

```http
POST /api/tasks
```

**Example response:**

```json
{
    "id": "generated-unique-id",
    "title": "Complete Math Homework",
    "description": "Finish exercises 1-10",
    "scheduledDate": "2026-12-05",
    "deadline": "2026-12-07",
    "completed": false,
    "priority": "High"
}
```

The backend generates a unique task ID and saves the task to the JSON file.

### Viewing Tasks

To retrieve all tasks, the frontend sends:

```http
GET /api/tasks
```

The backend returns a JSON array containing the saved tasks.

### Updating a Task

To modify an existing task:

```http
PUT /api/tasks/{id}
```

This endpoint allows users to update task details, priority, dates, and completion status.

### Deleting a Task

To delete an existing task:

```http
DELETE /api/tasks/{id}
```

The selected task is removed from the stored task collection.

### Using Task Templates

Users can select one of the predefined templates:

| Template | Default Priority | Description |
|---|---|---|
| Test | High | Prepare and study for a test. |
| Homework | Medium | Complete and submit homework. |
| Birthday | Low | Remember and celebrate a birthday. |

Selecting a template automatically fills the task creation form. Users can modify the information before submitting it.

## 6. Project Roadmap

The following roadmap tracks the development of Chronos.

### Project Setup

- [x] Create the initial project structure.
- [x] Configure Java and Maven.
- [x] Initialize Git repository.
- [x] Connect project to GitHub.
- [x] Configure Spring Boot.

### Backend Development

- [x] Create the Task class and task attributes.
- [x] Generate unique task IDs using UUID.
- [x] Implement task creation.
- [x] Implement task retrieval.
- [x] Implement task editing.
- [x] Implement task deletion.
- [x] Implement task completion and reopening.
- [x] Implement JSON data persistence.
- [x] Implement automatic task loading when the application starts.

### Frontend Development

- [x] Create the initial HTML dashboard.
- [x] Style the interface using CSS.
- [x] Connect the frontend to the Java backend.
- [x] Implement task creation forms.
- [x] Display existing tasks.
- [x] Display task statistics.
- [x] Implement task editing and deletion controls.
- [x] Implement task completion controls.

### Calendar Development

- [x] Create a monthly calendar interface.
- [x] Implement previous and next month navigation.
- [x] Highlight the current date.
- [x] Allow users to select individual dates.
- [x] Display scheduled tasks on calendar dates.
- [x] Display tasks associated with a selected date.
- [x] Connect calendar selections to task creation.

### Customization

- [x] Implement predefined task templates.
- [x] Add Test, Homework, and Birthday templates.
- [ ] Allow users to create custom templates.
- [ ] Implement custom task categories.
- [ ] Add task searching and filtering.

### Future Improvements

- [ ] Implement weekly and daily calendar views.
- [ ] Add time slots and time-blocking functionality.
- [ ] Implement recurring tasks.
- [ ] Add deadline reminders and notifications.
- [ ] Implement an Eisenhower Matrix for task prioritization.
- [ ] Add progress statistics and productivity tracking.
- [ ] Improve the user interface and accessibility.

## 7. Current Limitations

- Task information is stored locally rather than in a remote database.
- The application currently does not support multiple user accounts.
- The calendar primarily organizes tasks using their scheduled dates.
- Notifications and recurring tasks have not yet been implemented.
- Task templates are predefined rather than user-created.

## 8. Project Purpose

Chronos was developed as a personal project to explore Java application development, frontend and backend integration, REST API design, data persistence, and version control.

Beyond its technical objectives, the project aims to provide a practical tool for improving personal organization and time management.
