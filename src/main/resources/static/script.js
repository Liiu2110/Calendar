
const API = "/api/tasks";

const taskForm = document.getElementById("taskForm");
const taskList = document.getElementById("taskList");

const calendarDays = document.getElementById("calendarDays");

let tasks = [];

let currentDate = new Date();
let selectedDate = new Date();


// Task templates

const taskTemplates = {

    test: {
        title: "Test",
        description: "Prepare and study for a test.",
        priority: "High"
    },

    homework: {
        title: "Homework",
        description: "Complete and submit homework.",
        priority: "Medium"
    },

    birthday: {
        title: "Birthday",
        description: "Remember and celebrate a birthday.",
        priority: "Low"
    }

};


// Apply selected template
function applyTemplate(templateName) {

    const template = taskTemplates[templateName];

    if (!template) {
        return;
    }

    document.getElementById("title").value =
        template.title;

    document.getElementById("description").value =
        template.description;

    document.getElementById("priority").value =
        template.priority;

    // Set scheduled date to selected calendar date
    document.getElementById("scheduledDate").value =
        formatDate(selectedDate);

}


// Listen for template selection
document.querySelectorAll(".template-btn").forEach(button => {

    button.addEventListener("click", () => {

        const templateName = button.dataset.template;

        applyTemplate(templateName);

    });

});


// Format date as YYYY-MM-DD using local time
function formatDate(date) {

    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, "0");
    const day = String(date.getDate()).padStart(2, "0");

    return year + "-" + month + "-" + day;
}


// Display today's date
document.getElementById("today").textContent =
    new Date().toLocaleDateString();


// Retrieve tasks from Java
async function loadTasks() {

    try {

        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Could not retrieve tasks");
        }

        tasks = await response.json();

        displayTasks();
        renderCalendar();
        displaySelectedDay();

    } catch (error) {

        console.error(error);
        alert("Unable to load tasks.");

    }
}


// Display all tasks
function displayTasks() {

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


// Render monthly calendar
function renderCalendar() {

    calendarDays.innerHTML = "";

    const year = currentDate.getFullYear();
    const month = currentDate.getMonth();

    const monthName = currentDate.toLocaleDateString(
        "en-US",
        {
            month: "long",
            year: "numeric"
        }
    );

    document.getElementById("monthTitle").textContent =
        monthName;

    const firstDay = new Date(year, month, 1).getDay();

    const daysInMonth = new Date(year, month + 1, 0).getDate();

    const daysInPreviousMonth =
        new Date(year, month, 0).getDate();

    const today = formatDate(new Date());

    const selected = formatDate(selectedDate);

    // Display 42 calendar cells
    for (let i = 0; i < 42; i++) {

        let day;
        let cellDate;
        let isOtherMonth = false;

        if (i < firstDay) {

            day = daysInPreviousMonth - firstDay + i + 1;

            cellDate = new Date(
                year,
                month - 1,
                day
            );

            isOtherMonth = true;

        } else if (i >= firstDay + daysInMonth) {

            day = i - firstDay - daysInMonth + 1;

            cellDate = new Date(
                year,
                month + 1,
                day
            );

            isOtherMonth = true;

        } else {

            day = i - firstDay + 1;

            cellDate = new Date(
                year,
                month,
                day
            );

        }

        const dateString = formatDate(cellDate);

        const dayButton = document.createElement("button");

        dayButton.className = "calendar-day";
        dayButton.textContent = day;

        if (dateString === today) {
            dayButton.classList.add("today");
        }

        if (dateString === selected) {
            dayButton.classList.add("selected");
        }

        if (isOtherMonth) {
            dayButton.classList.add("other-month");
        }

        // Find tasks scheduled on this date
        const dayTasks = tasks.filter(task =>
            task.scheduledDate === dateString
        );

        if (dayTasks.length > 0) {

            const indicator = document.createElement("div");

            indicator.className = "task-indicator";

            indicator.textContent =
                dayTasks.length + " task(s)";

            dayButton.appendChild(indicator);

        }

        dayButton.addEventListener("click", () => {

            selectedDate = cellDate;
            currentDate = new Date(
                cellDate.getFullYear(),
                cellDate.getMonth(),
                1
            );

            document.getElementById("scheduledDate").value =
                dateString;

            renderCalendar();
            displaySelectedDay();

        });

        calendarDays.appendChild(dayButton);

    }

}


// Display tasks for the selected date
function displaySelectedDay() {

    const selected = formatDate(selectedDate);

    document.getElementById("selectedDateTitle").textContent =
        selectedDate.toLocaleDateString(
            "en-US",
            {
                weekday: "long",
                month: "long",
                day: "numeric",
                year: "numeric"
            }
        );

    const container = document.getElementById("selectedDayTasks");

    container.innerHTML = "";

    const dayTasks = tasks.filter(task =>
        task.scheduledDate === selected
    );

    if (dayTasks.length === 0) {

        container.textContent = "No tasks scheduled.";

        return;
    }

    dayTasks.forEach(task => {

        const card = document.createElement("div");

        card.className = "selected-task";

        const title = document.createElement("strong");
        title.textContent = task.title;

        const details = document.createElement("p");

        details.textContent =
            "Priority: " + task.priority +
            " | " + (task.completed ? "Completed" : "Pending");

        card.append(title, details);

        container.appendChild(card);

    });

}



// Previous month
document.getElementById("previousMonth").addEventListener(
    "click",
    () => {

        currentDate = new Date(
            currentDate.getFullYear(),
            currentDate.getMonth() - 1,
            1
        );

        renderCalendar();

    }
);


// Next month
document.getElementById("nextMonth").addEventListener(
    "click",
    () => {

        currentDate = new Date(
            currentDate.getFullYear(),
            currentDate.getMonth() + 1,
            1
        );

        renderCalendar();

    }
);


// Return to today
document.getElementById("todayButton").addEventListener(
    "click",
    () => {

        currentDate = new Date();
        selectedDate = new Date();

        document.getElementById("scheduledDate").value =
            formatDate(selectedDate);

        renderCalendar();
        displaySelectedDay();

    }
);


// Create a task
taskForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const task = {

        title: document.getElementById("title").value,

        description:
            document.getElementById("description").value,

        scheduledDate:
            document.getElementById("scheduledDate").value || null,

        deadline:
            document.getElementById("deadline").value || null,

        priority:
            document.getElementById("priority").value,

        completed: false

    };

    const response = await fetch(API, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(task)

    });

    if (!response.ok) {
        alert("Could not create task.");
        return;
    }

    if (task.scheduledDate) {

        selectedDate = new Date(
            task.scheduledDate + "T12:00:00"
        );

        currentDate = new Date(
            selectedDate.getFullYear(),
            selectedDate.getMonth(),
            1
        );

    }

    taskForm.reset();

    document.getElementById("scheduledDate").value =
        formatDate(selectedDate);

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


// Edit a task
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


// Initialize application
document.getElementById("scheduledDate").value =
    formatDate(selectedDate);

loadTasks();
