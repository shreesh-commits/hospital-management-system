const API_URL = "/api/v1/patients";

let editingPatientId = null;

// Load patients when page opens
document.addEventListener("DOMContentLoaded", () => {
    getAllPatients();
});

// Display messages
function showMessage(message, type = "success") {
    const alertBox = document.createElement("div");

    alertBox.className = `alert alert-${type} alert-dismissible fade show`;

    alertBox.textContent = message;

    const closeButton = document.createElement("button");
    closeButton.type = "button";
    closeButton.className = "btn-close";
    closeButton.setAttribute("data-bs-dismiss", "alert");

    alertBox.appendChild(closeButton);

    const container = document.querySelector(".container");
    container.prepend(alertBox);

    setTimeout(() => alertBox.remove(), 4000);
}

// Get all patients
async function getAllPatients() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch patients");
        }

        const patients = await response.json();

        displayPatients(patients);
        updateDashboard(patients);

    } catch (error) {
        showMessage(error.message, "danger");
    }
}

// Display patients in table
function displayPatients(patients) {
    const tableBody = document.getElementById("patientTableBody");

    tableBody.innerHTML = "";

    if (patients.length === 0) {
        tableBody.innerHTML = `
            <tr>
                <td colspan="8" class="text-center">
                    No patient records found
                </td>
            </tr>
        `;
        return;
    }

    patients.forEach(patient => {
        const row = document.createElement("tr");

        const values = [
            patient.patientId,
            patient.patientName,
            patient.age,
            patient.gender,
            patient.admissionDate,
            patient.ailment,
            patient.assignedDoctor
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.className = "btn btn-warning btn-sm me-2";
        editButton.textContent = "Edit";
        editButton.addEventListener("click", () => editPatient(patient));

        const deleteButton = document.createElement("button");
        deleteButton.className = "btn btn-danger btn-sm";
        deleteButton.textContent = "Delete";
        deleteButton.addEventListener("click", () =>
            deletePatient(patient.patientId)
        );

        actionCell.append(editButton, deleteButton);
        row.appendChild(actionCell);

        tableBody.appendChild(row);
    });
}

// Update dashboard statistics
function updateDashboard(patients) {
    document.getElementById("totalPatients").textContent = patients.length;

    const doctors = new Set(
        patients.map(patient => patient.assignedDoctor.toLowerCase())
    );

    document.getElementById("totalDoctors").textContent = doctors.size;
}

// Add or update patient
const patientForm = document.getElementById("patientForm");

patientForm.addEventListener("submit", async function(event) {
    event.preventDefault();

    const patient = {
        patientName: document.getElementById("patientName").value.trim(),
        age: Number(document.getElementById("age").value),
        gender: document.getElementById("gender").value,
        admissionDate: document.getElementById("admissionDate").value,
        ailment: document.getElementById("ailment").value.trim(),
        assignedDoctor: document.getElementById("assignedDoctor").value.trim()
    };

    if (!patient.patientName || !patient.ailment || !patient.assignedDoctor) {
        showMessage("Please fill all required fields.", "danger");
        return;
    }

    if (patient.age < 0 || patient.age > 120) {
        showMessage("Age must be between 0 and 120.", "danger");
        return;
    }

    try {
        const url = editingPatientId
            ? `${API_URL}/${editingPatientId}`
            : API_URL;

        const method = editingPatientId ? "PUT" : "POST";

        const response = await fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(patient)
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || "Unable to save patient");
        }

        showMessage(
            editingPatientId
                ? "Patient updated successfully!"
                : "Patient added successfully!"
        );

        this.reset();
        resetEditMode();
        getAllPatients();

    } catch (error) {
        showMessage(error.message, "danger");
    }
});

// Reset edit mode whenever the form is cleared
patientForm.addEventListener("reset", () => {
    resetEditMode();
});

// Edit patient
function editPatient(patient) {
    editingPatientId = patient.patientId;

    document.getElementById("patientName").value = patient.patientName;
    document.getElementById("age").value = patient.age;
    document.getElementById("gender").value = patient.gender;
    document.getElementById("admissionDate").value = patient.admissionDate;
    document.getElementById("ailment").value = patient.ailment;
    document.getElementById("assignedDoctor").value = patient.assignedDoctor;

    document.getElementById("submitBtn").textContent = "Update Patient";

    window.scrollTo({ top: 0, behavior: "smooth" });
}

// Reset edit mode
function resetEditMode() {
    editingPatientId = null;

    document.getElementById("submitBtn").textContent = "Add Patient";
}

// Delete patient
async function deletePatient(patientId) {
    if (!confirm("Are you sure you want to delete this patient?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${patientId}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete patient");
        }

        showMessage("Patient deleted successfully!");
        getAllPatients();

    } catch (error) {
        showMessage(error.message, "danger");
    }
}

// Admission date report
async function getAdmissionReport() {
    const start = document.getElementById("startDate").value;
    const end = document.getElementById("endDate").value;

    if (!start || !end || start > end) {
        showMessage("Please select a valid date range.", "danger");
        return;
    }

    loadReport(`${API_URL}/reports/admissions?start=${start}&end=${end}`);
}

// Ailment report
function getAilmentReport() {
    const ailment = document.getElementById("reportAilment").value.trim();

    if (!ailment) {
        showMessage("Please enter an ailment.", "danger");
        return;
    }

    loadReport(
        `${API_URL}/reports/ailment?ailment=${encodeURIComponent(ailment)}`
    );
}

// Doctor report
function getDoctorReport() {
    const doctor = document.getElementById("reportDoctor").value.trim();

    if (!doctor) {
        showMessage("Please enter a doctor name.", "danger");
        return;
    }

    loadReport(
        `${API_URL}/reports/doctor?doctor=${encodeURIComponent(doctor)}`
    );
}

// Load report results
async function loadReport(url) {
    try {
        const response = await fetch(url);

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || "Unable to load report");
        }

        const patients = await response.json();

        displayPatients(patients);

        // Dashboard statistics remain unchanged during report searches

        document.getElementById("reportResults").textContent =
            `Report generated successfully. ${patients.length} patient(s) found.`;

    } catch (error) {
        showMessage(error.message, "danger");
    }
}

// Doctor-wise patient count
async function getDoctorCount() {
    try {
        const response = await fetch(`${API_URL}/reports/doctor-count`);

        if (!response.ok) {
            throw new Error("Unable to load doctor statistics");
        }

        const data = await response.json();

        const resultDiv = document.getElementById("reportResults");

        resultDiv.innerHTML = "<h6>Doctor-wise Patient Count</h6>";

        const table = document.createElement("table");
        table.className = "table table-bordered";

        table.innerHTML = `
            <thead>
                <tr>
                    <th>Doctor</th>
                    <th>Patient Count</th>
                </tr>
            </thead>
        `;

        const tbody = document.createElement("tbody");

        data.forEach(item => {
            const row = document.createElement("tr");

            const doctorCell = document.createElement("td");
            doctorCell.textContent = item.doctor;

            const countCell = document.createElement("td");
            countCell.textContent = item.patientCount;

            row.append(doctorCell, countCell);
            tbody.appendChild(row);
        });

        table.appendChild(tbody);
        resultDiv.appendChild(table);

    } catch (error) {
        showMessage(error.message, "danger");
    }
}