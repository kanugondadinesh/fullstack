// script.js
const API_URL = "http://localhost:8080/api/apartment-complaints";

window.onload = function () {
  loadComplaints();
};

function renderTable(complaints) {
  const tbody = document.getElementById("complaintTableBody");
  tbody.innerHTML = "";
  complaints.forEach((c) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${c.complaintId}</td>
      <td>${c.residentName}</td>
      <td>${c.apartmentNumber}</td>
      <td>${c.complaintCategory}</td>
      <td>${c.complaintDescription || "-"}</td>
      <td>${c.priorityLevel || "-"}</td>
      <td>${c.assignedStaff || "-"}</td>
      <td>${c.complaintDate || "-"}</td>
      <td>${c.complaintStatus || "-"}</td>
      <td>
        <button class="edit" onclick="editComplaint(${c.complaintId})">Edit</button>
        <button class="danger" onclick="deleteComplaint(${c.complaintId})">Delete</button>
      </td>
    `;
    tbody.appendChild(row);
  });
}

async function loadComplaints() {
  const res = await fetch(API_URL);
  const data = await res.json();
  renderTable(data);
}

async function getById() {
  const id = document.getElementById("searchId").value;
  if (!id) return;
  const res = await fetch(`${API_URL}/${id}`);
  const data = await res.json();
  renderTable([data]);
}

document.getElementById("complaintForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const id = document.getElementById("complaintId").value;
  const complaint = {
    residentName: document.getElementById("residentName").value,
    apartmentNumber: document.getElementById("apartmentNumber").value,
    complaintCategory: document.getElementById("complaintCategory").value,
    complaintDescription: document.getElementById("complaintDescription").value,
    priorityLevel: document.getElementById("priorityLevel").value,
    assignedStaff: document.getElementById("assignedStaff").value,
    complaintDate: document.getElementById("complaintDate").value || null,
    complaintStatus: document.getElementById("complaintStatus").value
  };
  if (id) {
    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(complaint)
    });
  } else {
    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(complaint)
    });
  }
  resetForm();
  loadComplaints();
});

async function editComplaint(id) {
  const res = await fetch(`${API_URL}/${id}`);
  const c = await res.json();
  document.getElementById("complaintId").value = c.complaintId;
  document.getElementById("residentName").value = c.residentName;
  document.getElementById("apartmentNumber").value = c.apartmentNumber;
  document.getElementById("complaintCategory").value = c.complaintCategory;
  document.getElementById("complaintDescription").value = c.complaintDescription || "";
  document.getElementById("priorityLevel").value = c.priorityLevel || "";
  document.getElementById("assignedStaff").value = c.assignedStaff || "";
  document.getElementById("complaintDate").value = c.complaintDate || "";
  document.getElementById("complaintStatus").value = c.complaintStatus || "";
  document.getElementById("formTitle").innerText = "Update Complaint";
  document.getElementById("submitBtn").innerText = "Update";
}

async function deleteComplaint(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  loadComplaints();
}

function resetForm() {
  document.getElementById("complaintForm").reset();
  document.getElementById("complaintId").value = "";
  document.getElementById("formTitle").innerText = "Register Complaint";
  document.getElementById("submitBtn").innerText = "Save";
}