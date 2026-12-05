const API_URL = "http://localhost:8080/api/patients";

window.onload = function () {
  loadProducts();
};

function renderTable(patients) {
  const tbody = document.getElementById("patientTableBody");
  tbody.innerHTML = "";
  patients.forEach((p) => {
    const row = document.createElement("tr");
    const statusClass = p.patientStatus === "DISCHARGED" ? "badge-discharged" : "badge-admitted";
    row.innerHTML = `
      <td>${p.id}</td>
      <td>${p.patientName}</td>
      <td>${p.age}</td>
      <td>${p.gender || "-"}</td>
      <td>${p.phoneNumber || "-"}</td>
      <td>${p.disease || "-"}</td>
      <td>${p.doctorName || "-"}</td>
      <td>${p.admissionDate || "-"}</td>
      <td>${p.roomNumber || "-"}</td>
      <td class="${statusClass}">${p.patientStatus || "-"}</td>
      <td>
        <button class="edit" onclick="editPatient(${p.id})">Edit</button>
        <button class="danger" onclick="deletePatient(${p.id})">Delete</button>
      </td>
    `;
    tbody.appendChild(row);
  });
}

async function loadProducts() {
  const res = await fetch(API_URL);
  const data = await res.json();
  renderTable(data);
}

async function loadPatients() {
  loadProducts();
}

document.getElementById("patientForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const id = document.getElementById("patientId").value;
  const patient = {
    patientName: document.getElementById("patientName").value,
    age: parseInt(document.getElementById("age").value),
    gender: document.getElementById("gender").value,
    phoneNumber: document.getElementById("phoneNumber").value,
    disease: document.getElementById("disease").value,
    doctorName: document.getElementById("doctorName").value,
    admissionDate: document.getElementById("admissionDate").value || null,
    roomNumber: document.getElementById("roomNumber").value,
    patientStatus: document.getElementById("patientStatus").value || "ADMITTED"
  };
  if (id) {
    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(patient)
    });
  } else {
    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(patient)
    });
  }
  resetForm();
  loadPatients();
});

async function editPatient(id) {
  const res = await fetch(`${API_URL}/${id}`);
  const p = await res.json();
  document.getElementById("patientId").value = p.id;
  document.getElementById("patientName").value = p.patientName;
  document.getElementById("age").value = p.age;
  document.getElementById("gender").value = p.gender || "";
  document.getElementById("phoneNumber").value = p.phoneNumber || "";
  document.getElementById("disease").value = p.disease || "";
  document.getElementById("doctorName").value = p.doctorName || "";
  document.getElementById("admissionDate").value = p.admissionDate || "";
  document.getElementById("roomNumber").value = p.roomNumber || "";
  document.getElementById("patientStatus").value = p.patientStatus || "";
  document.getElementById("formTitle").innerText = "Update Patient";
  document.getElementById("submitBtn").innerText = "Update Patient";
}

async function deletePatient(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  loadPatients();
}

async function filterByDoctor() {
  const doc = document.getElementById("searchDoctor").value.trim();
  if (!doc) return;
  const res = await fetch(`${API_URL}/doctor/${encodeURIComponent(doc)}`);
  renderTable(await res.json());
}

async function filterByDisease() {
  const dis = document.getElementById("searchDisease").value.trim();
  if (!dis) return;
  const res = await fetch(`${API_URL}/disease/${encodeURIComponent(dis)}`);
  renderTable(await res.json());
}

async function filterByStatus() {
  const stat = document.getElementById("searchStatus").value.trim();
  if (!stat) return;
  const res = await fetch(`${API_URL}/status/${encodeURIComponent(stat)}`);
  renderTable(await res.json());
}

async function filterByAgeAbove() {
  const age = document.getElementById("searchAge").value;
  if (age === "") return;
  const res = await fetch(`${API_URL}/age/above/${age}`);
  renderTable(await res.json());
}

function resetForm() {
  document.getElementById("patientForm").reset();
  document.getElementById("patientId").value = "";
  document.getElementById("formTitle").innerText = "Register Patient";
  document.getElementById("submitBtn").innerText = "Register Patient";
}