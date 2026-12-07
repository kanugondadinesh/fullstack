// script.js
const API_URL = "http://localhost:8080/api/service-requests";

window.onload = function () {
  loadRequests();
};

function renderTable(requests) {
  const tbody = document.getElementById("serviceTableBody");
  tbody.innerHTML = "";
  requests.forEach((r) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${r.requestId}</td>
      <td>${r.customerName}</td>
      <td>${r.mobileBrand}</td>
      <td>${r.mobileModel}</td>
      <td>${r.issueDescription || "-"}</td>
      <td>${r.serviceStatus || "-"}</td>
      <td>${r.estimatedCost}</td>
      <td>${r.receivedDate || "-"}</td>
      <td>
        <button class="edit" onclick="editRequest(${r.requestId})">Edit</button>
        <button class="danger" onclick="deleteRequest(${r.requestId})">Delete</button>
      </td>
    `;
    tbody.appendChild(row);
  });
}

async function loadRequests() {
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

document.getElementById("serviceForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const id = document.getElementById("requestId").value;
  const request = {
    customerName: document.getElementById("customerName").value,
    mobileBrand: document.getElementById("mobileBrand").value,
    mobileModel: document.getElementById("mobileModel").value,
    issueDescription: document.getElementById("issueDescription").value,
    serviceStatus: document.getElementById("serviceStatus").value,
    estimatedCost: parseFloat(document.getElementById("estimatedCost").value),
    receivedDate: document.getElementById("receivedDate").value || null
  };
  if (id) {
    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(request)
    });
  } else {
    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(request)
    });
  }
  resetForm();
  loadRequests();
});

async function editRequest(id) {
  const res = await fetch(`${API_URL}/${id}`);
  const r = await res.json();
  document.getElementById("requestId").value = r.requestId;
  document.getElementById("customerName").value = r.customerName;
  document.getElementById("mobileBrand").value = r.mobileBrand;
  document.getElementById("mobileModel").value = r.mobileModel;
  document.getElementById("issueDescription").value = r.issueDescription || "";
  document.getElementById("serviceStatus").value = r.serviceStatus || "";
  document.getElementById("estimatedCost").value = r.estimatedCost;
  document.getElementById("receivedDate").value = r.receivedDate || "";
  document.getElementById("formTitle").innerText = "Update Service Request";
  document.getElementById("submitBtn").innerText = "Update";
}

async function deleteRequest(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  loadRequests();
}

function resetForm() {
  document.getElementById("serviceForm").reset();
  document.getElementById("requestId").value = "";
  document.getElementById("formTitle").innerText = "Add Service Request";
  document.getElementById("submitBtn").innerText = "Save";
}