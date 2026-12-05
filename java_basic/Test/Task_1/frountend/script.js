// script.js
const API_URL = "http://localhost:8080/api/freelance-projects";

window.onload = function () {
  loadProjects();
};

function renderTable(projects) {
  const tbody = document.getElementById("projectTableBody");
  tbody.innerHTML = "";
  projects.forEach((p) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${p.projectId}</td>
      <td>${p.projectTitle}</td>
      <td>${p.clientName}</td>
      <td>${p.technology}</td>
      <td>${p.projectDescription || "-"}</td>
      <td>${p.budget}</td>
      <td>${p.deadline || "-"}</td>
      <td>${p.projectStatus || "-"}</td>
      <td>
        <button class="edit" onclick="editProject(${p.projectId})">Edit</button>
        <button class="danger" onclick="deleteProject(${p.projectId})">Delete</button>
      </td>
    `;
    tbody.appendChild(row);
  });
}

async function loadProjects() {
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

document.getElementById("projectForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const id = document.getElementById("projectId").value;
  const project = {
    projectTitle: document.getElementById("projectTitle").value,
    clientName: document.getElementById("clientName").value,
    technology: document.getElementById("technology").value,
    projectDescription: document.getElementById("projectDescription").value,
    budget: parseFloat(document.getElementById("budget").value),
    deadline: document.getElementById("deadline").value || null,
    projectStatus: document.getElementById("projectStatus").value
  };
  if (id) {
    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(project)
    });
  } else {
    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(project)
    });
  }
  resetForm();
  loadProjects();
});

async function editProject(id) {
  const res = await fetch(`${API_URL}/${id}`);
  const p = await res.json();
  document.getElementById("projectId").value = p.projectId;
  document.getElementById("projectTitle").value = p.projectTitle;
  document.getElementById("clientName").value = p.clientName;
  document.getElementById("technology").value = p.technology;
  document.getElementById("projectDescription").value = p.projectDescription || "";
  document.getElementById("budget").value = p.budget;
  document.getElementById("deadline").value = p.deadline || "";
  document.getElementById("projectStatus").value = p.projectStatus || "";
  document.getElementById("formTitle").innerText = "Update Project";
  document.getElementById("submitBtn").innerText = "Update";
}

async function deleteProject(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  loadProjects();
}

function resetForm() {
  document.getElementById("projectForm").reset();
  document.getElementById("projectId").value = "";
  document.getElementById("formTitle").innerText = "Add Project";
  document.getElementById("submitBtn").innerText = "Save";
}