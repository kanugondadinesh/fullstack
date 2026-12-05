package com.example.Task_3.services;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Task_3.DAO.ProductDAO;
import com.example.Task_3.Model.Product;

@Service
public class ProductServices {
    public final ProductDAO dao;

    ProductServices(ProductDAO dao) {
        this.dao = dao;
    }

    public Product saveProd(Product product) {
        return dao.saveProduct(product);
    }

    public List<Product> getAllProd() {
        return dao.getAllProducts();
    }

    public Product getProdById(int id) {
        return dao.GetProductById(id);
    }

    public Product updateProdu(int id, Product product) {
        return dao.updateProduct(id, product);
    }

    public void deleteProdById(int id) {
        dao.deleteProductById(id);
    }

    public List<Product> GetProductByCat(String category) {
        return dao.GetProductByCategory(category);
    }

    public List<Product> GetProductByBr(String brand) {
        return dao.GetProductByBrand(brand);
    }

    public List<Product> GetProductByLowStock(int quantity) {
        return dao.GetProductByLowStock(quantity);
    }

    public List<Product> GetAvailableProduct() {
        return dao.GetAvailableProducts();
    }
}