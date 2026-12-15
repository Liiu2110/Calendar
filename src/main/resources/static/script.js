
const API = "/api/tasks";

const taskForm = document.getElementById("taskForm");
const taskList = document.getElementById("taskList");

// Display today's date
document.getElementById("today").textContent =
    new Date().toLocaleDateString();

// Retrieve tasks from Java
async function loadTasks() {

    const response = await fetch(API);
    const tasks = await response.json();

    displayTasks(tasks);
}

// Display tasks on the page
function displayTasks(tasks) {

    taskList.innerHTML = "";

    let completed = 0;

    tasks.forEach(task => {

        if (task.completed) {
            completed++;
        }

        const card = document.createElement("div");
        card.className = "task-card";

        const title = document.createElement("h3");
        title.textContent = task.title;

        if (task.completed) {
            title.classList.add("completed");
        }

        const description = document.createElement("p");
        description.textContent = task.description || "";

        const dates = document.createElement("p");
        dates.textContent =
            "Scheduled: " + (task.scheduledDate || "Not set") +
            " | Deadline: " + (task.deadline || "Not set");

        const priority = document.createElement("p");
        priority.className = "priority";
        priority.textContent = "Priority: " + task.priority;

        const actions = document.createElement("div");
        actions.className = "task-actions";

        const completeButton = document.createElement("button");
        completeButton.textContent =
            task.completed ? "Reopen" : "Complete";

        completeButton.addEventListener("click", () => {
            updateTask(task, {
                completed: !task.completed
            });
        });

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";

        editButton.addEventListener("click", () => {
            editTask(task);
        });

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";

        deleteButton.addEventListener("click", () => {
            deleteTask(task.id);
        });

        actions.append(
            completeButton,
            editButton,
            deleteButton
        );

        card.append(
            title,
            description,
            dates,
            priority,
            actions
        );

        taskList.appendChild(card);
    });

    document.getElementById("totalTasks").textContent =
        tasks.length;

    document.getElementById("completedTasks").textContent =
        completed;

    document.getElementById("remainingTasks").textContent =
        tasks.length - completed;
}

// Create a task
taskForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const task = {
        title: document.getElementById("title").value,
        description: document.getElementById("description").value,
        scheduledDate: document.getElementById("scheduledDate").value || null,
        deadline: document.getElementById("deadline").value || null,
        priority: document.getElementById("priority").value,
        completed: false
    };

    await fetch(API, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(task)
    });

    taskForm.reset();

    loadTasks();
});

// Update a task
async function updateTask(task, changes) {

    const updatedTask = {
        ...task,
        ...changes
    };

    await fetch(API + "/" + task.id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(updatedTask)
    });

    loadTasks();
}

// Edit task details
async function editTask(task) {

    const title = prompt("Task title:", task.title);

    if (title === null || title.trim() === "") {
        return;
    }

    const description = prompt(
        "Description:",
        task.description || ""
    );

    if (description === null) {
        return;
    }

    const updatedTask = {
        ...task,
        title: title.trim(),
        description: description
    };

    await fetch(API + "/" + task.id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(updatedTask)
    });

    loadTasks();
}

// Delete a task
async function deleteTask(id) {

    if (!confirm("Are you sure you want to delete this task?")) {
        return;
    }

    await fetch(API + "/" + id, {
        method: "DELETE"
    });

    loadTasks();
}

// Load tasks when opening the page
loadTasks();
