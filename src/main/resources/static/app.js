
const API_URL = "/shifts";
let editingShiftId = null;

async function loadShifts() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Could not load shifts");
        }

        const shifts = await response.json();

        displayShifts(shifts);
        updateStatistics(shifts);

    } catch (error) {
        console.error("Error:", error);
    }
}

function displayShifts(shifts) {
    const tableBody = document.getElementById("shiftTableBody");

    tableBody.innerHTML = "";

    shifts.forEach(shift => {
        const row = document.createElement("tr");

        const employeeName = shift.employee
            ? shift.employee.name
            : "Not assigned";

        row.innerHTML = `
            <td>${shift.date}</td>
            <td>${shift.startTime.substring(0, 5)} - ${shift.endTime.substring(0, 5)}</td>
            <td>${shift.location}</td>
            <td>${employeeName}</td>
            <td>
                <span class="status-badge ${shift.status === "ASSIGNED" ? "assigned" : "unassigned"}">
                    ${shift.status}
                </span>
            </td>
            <td>
                <button onclick="editShift(${shift.id})">Edit</button>
                ${
                    shift.employee
                    ? `<button onclick="unassignShift(${shift.id})">Unassign</button>`
                    : ""
                }
                <button onclick="deleteShift(${shift.id})">Delete</button>
            </td>
        `;

        tableBody.appendChild(row);
    });
}

function updateStatistics(shifts) {
    document.getElementById("totalShifts").textContent = shifts.length;

    document.getElementById("assignedShifts").textContent =
        shifts.filter(shift => shift.status === "ASSIGNED").length;

    document.getElementById("unassignedShifts").textContent =
        shifts.filter(shift => shift.status === "UNASSIGNED").length;
}

async function deleteShift(id) {
    const confirmed = confirm("Are you sure you want to delete this shift?");

    if (!confirmed) return;

    try {
        const response = await fetch(`/shifts/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Could not delete shift");
        }

        loadShifts();

    } catch (error) {
        alert(error.message);
    }
}

document.addEventListener("DOMContentLoaded", loadShifts);

const addShiftBtn = document.getElementById("addShiftBtn");
const shiftFormSection = document.getElementById("shiftFormSection");
const cancelShiftBtn = document.getElementById("cancelShiftBtn");

addShiftBtn.addEventListener("click", function() {
    editingShiftId = null;
    shiftForm.reset();

    document.getElementById("formTitle").textContent = "Add New Shift";

    shiftFormSection.hidden = false;
});

cancelShiftBtn.addEventListener("click", function() {
    shiftFormSection.hidden = true;
});

async function loadEmployees() {
    try {
        const response = await fetch("/employees");

        if (!response.ok) {
            throw new Error("Could not load employees");
        }

        const employees = await response.json();

        const employeeSelect = document.getElementById("employeeId");

        employees.forEach(employee => {
            const option = document.createElement("option");

            option.value = employee.id;
            option.textContent = employee.name;

            employeeSelect.appendChild(option);
        });

    } catch (error) {
        console.error("Error loading employees:", error);
    }
}

document.addEventListener("DOMContentLoaded", loadEmployees);


const shiftForm = document.getElementById("shiftForm");

shiftForm.addEventListener("submit", async function(event) {
    event.preventDefault();

    const employeeId = document.getElementById("employeeId").value;

    const newShift = {
        date: document.getElementById("shiftDate").value,
        startTime: document.getElementById("startTime").value,
        endTime: document.getElementById("endTime").value,
        location: document.getElementById("location").value,
        employee: employeeId ? { id: Number(employeeId) } : null
    };
    const isEditing = editingShiftId !== null;
    try {
        const url = editingShiftId
    ? `/shifts/${editingShiftId}`
    : "/shifts";

const method = editingShiftId ? "PUT" : "POST";

const response = await fetch(url, {
    method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(newShift)
        });

        if (!response.ok) {
            throw new Error("Could not save shift");
        }
       const successMessage = isEditing
            ? "Shift updated successfully!"
            : "Shift added successfully!";
        editingShiftId = null;
        shiftForm.reset();
        shiftFormSection.hidden = true;

        await loadShifts();

        alert(successMessage);

    } catch (error) {
        alert(error.message);
    }
});


async function editShift(id) {
    try {
        const response = await fetch("/shifts");

        if (!response.ok) {
            throw new Error("Could not load shifts");
        }

        const shifts = await response.json();

        const shift = shifts.find(item => item.id === id);

        if (!shift) {
            throw new Error("Shift not found");
        }

        document.getElementById("shiftDate").value = shift.date;
        document.getElementById("startTime").value = shift.startTime.substring(0, 5);
        document.getElementById("endTime").value = shift.endTime.substring(0, 5);
        document.getElementById("location").value = shift.location;

        document.getElementById("employeeId").value =
            shift.employee ? shift.employee.id : "";

        document.getElementById("formTitle").textContent = "Edit Shift";
        editingShiftId = id;
        shiftFormSection.hidden = false;

    } catch (error) {
        alert(error.message);
    }
}


async function unassignShift(id) {
    const confirmed = confirm(
        "Are you sure you want to unassign this employee?"
    );

    if (!confirmed) return;

    try {
        const response = await fetch(`/shifts/${id}/unassign`, {
            method: "PATCH"
        });

        if (!response.ok) {
            throw new Error("Could not unassign employee");
        }

        await loadShifts();

        alert("Employee unassigned successfully!");

    } catch (error) {
        alert(error.message);
    }
}

function filterShifts() {
    const searchText = document
        .getElementById("searchInput")
        .value.toLowerCase();

    const rows = document.querySelectorAll("#shiftTableBody tr");

    rows.forEach(row => {
        const rowText = row.textContent.toLowerCase();
        row.style.display = rowText.includes(searchText) ? "" : "none";
    });
}
document.getElementById("searchInput").addEventListener("input", filterShifts);


