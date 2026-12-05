const apiUrl = "http://localhost:1010/api/employee";

document.addEventListener("DOMContentLoaded", loadEmployees);

document.getElementById("empForm").addEventListener("submit", async (e) => {
    e.preventDefault();
    const id = document.getElementById("empId").value;
    const emp = {
        employeeName: document.getElementById("employeeName").value,
        email: document.getElementById("email").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        designation: document.getElementById("designation").value,
        department: document.getElementById("department").value,
        salary: Number(document.getElementById("salary").value),
        joiningDate: document.getElementById("joiningDate").value,
        employmentStatus: document.getElementById("employmentStatus").value
    };
    if (id) {
        await fetch(`${apiUrl}/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(emp)
        });
    } else {
        await fetch(apiUrl, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(emp)
        });
    }
    resetForm();
    loadEmployees();
});

async function loadEmployees() {
    const res = await fetch(apiUrl);
    const data = await res.json();
    renderTable(data);
}

async function searchById() {
    const id = document.getElementById("searchId").value;
    if (!id) return loadEmployees();
    const res = await fetch(`${apiUrl}/${id}`);
    if (res.ok) {
        const emp = await res.json();
        renderTable(emp ? [emp] : []);
    } else {
        renderTable([]);
    }
}

async function searchByDept() {
    const dept = document.getElementById("searchDept").value;
    if (!dept) return loadEmployees();
    const res = await fetch(`${apiUrl}/dept/${dept}`);
    const data = await res.json();
    renderTable(data);
}

function renderTable(list) {
    const tbody = document.getElementById("empTable");
    tbody.innerHTML = "";
    list.forEach(emp => {
        tbody.innerHTML += `
            <tr>
                <td>${emp.id}</td>
                <td>${emp.employeeName}</td>
                <td>${emp.email}</td>
                <td>${emp.phoneNumber}</td>
                <td>${emp.designation}</td>
                <td>${emp.department}</td>
                <td>${emp.salary}</td>
                <td>${emp.joiningDate}</td>
                <td>${emp.employmentStatus}</td>
                <td>
                    <button class="edit-btn" onclick="editEmp(${emp.id})">Edit</button>
                    <button class="del-btn" onclick="deleteEmp(${emp.id})">Delete</button>
                </td>
            </tr>
        `;
    });
}

async function editEmp(id) {
    const res = await fetch(`${apiUrl}/${id}`);
    const emp = await res.json();
    document.getElementById("empId").value = emp.id;
    document.getElementById("employeeName").value = emp.employeeName;
    document.getElementById("email").value = emp.email;
    document.getElementById("phoneNumber").value = emp.phoneNumber;
    document.getElementById("designation").value = emp.designation;
    document.getElementById("department").value = emp.department;
    document.getElementById("salary").value = emp.salary;
    document.getElementById("joiningDate").value = emp.joiningDate;
    document.getElementById("employmentStatus").value = emp.employmentStatus;
    document.getElementById("saveBtn").innerText = "Update Employee";
    document.getElementById("cancelBtn").style.display = "inline-block";
}

async function deleteEmp(id) {
    await fetch(`${apiUrl}/${id}`, { method: "DELETE" });
    loadEmployees();
}

document.getElementById("cancelBtn").addEventListener("click", resetForm);

function resetForm() {
    document.getElementById("empForm").reset();
    document.getElementById("empId").value = "";
    document.getElementById("saveBtn").innerText = "Add Employee";
    document.getElementById("cancelBtn").style.display = "none";
}