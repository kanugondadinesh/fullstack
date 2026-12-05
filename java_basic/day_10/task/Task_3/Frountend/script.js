// script.js
const API_URL = "http://localhost:8080/api/products";

window.onload = function () {
  loadProducts();
};

function renderTable(products) {
  const tbody = document.getElementById("productTableBody");
  tbody.innerHTML = "";
  products.forEach((p) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${p.id}</td>
      <td>${p.productName}</td>
      <td>${p.category}</td>
      <td>${p.brand || "-"}</td>
      <td>${p.price}</td>
      <td>${p.quantity}</td>
      <td>${p.supplierName || "-"}</td>
      <td class="${p.availability ? "badge-yes" : "badge-no"}">${p.availability ? "Yes" : "No"}</td>
      <td>
        <button class="edit" onclick="editProduct(${p.id})">Edit</button>
        <button class="danger" onclick="deleteProduct(${p.id})">Delete</button>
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

document.getElementById("productForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const id = document.getElementById("productId").value;
  const quantity = parseInt(document.getElementById("quantity").value);
  const product = {
    productName: document.getElementById("productName").value,
    category: document.getElementById("category").value,
    brand: document.getElementById("brand").value,
    price: parseFloat(document.getElementById("price").value),
    quantity: quantity,
    supplierName: document.getElementById("supplierName").value,
    availability: quantity > 0
  };
  if (id) {
    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(product)
    });
  } else {
    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(product)
    });
  }
  resetForm();
  loadProducts();
});

async function editProduct(id) {
  const res = await fetch(`${API_URL}/${id}`);
  const p = await res.json();
  document.getElementById("productId").value = p.id;
  document.getElementById("productName").value = p.productName;
  document.getElementById("category").value = p.category;
  document.getElementById("brand").value = p.brand || "";
  document.getElementById("price").value = p.price;
  document.getElementById("quantity").value = p.quantity;
  document.getElementById("supplierName").value = p.supplierName || "";
  document.getElementById("formTitle").innerText = "Update Product";
  document.getElementById("submitBtn").innerText = "Update Product";
}

async function deleteProduct(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  loadProducts();
}

async function filterByCategory() {
  const cat = document.getElementById("searchCategory").value.trim();
  if (!cat) return;
  const res = await fetch(`${API_URL}/category/${cat}`);
  renderTable(await res.json());
}

async function filterByBrand() {
  const brand = document.getElementById("searchBrand").value.trim();
  if (!brand) return;
  const res = await fetch(`${API_URL}/brand/${brand}`);
  renderTable(await res.json());
}

async function filterByLowStock() {
  const qty = document.getElementById("searchLowStock").value;
  if (qty === "") return;
  const res = await fetch(`${API_URL}/low-stock/${qty}`);
  renderTable(await res.json());
}

async function filterAvailable() {
  const res = await fetch(`${API_URL}/available`);
  renderTable(await res.json());
}

function resetForm() {
  document.getElementById("productForm").reset();
  document.getElementById("productId").value = "";
  document.getElementById("formTitle").innerText = "Add Product";
  document.getElementById("submitBtn").innerText = "Save Product";
}