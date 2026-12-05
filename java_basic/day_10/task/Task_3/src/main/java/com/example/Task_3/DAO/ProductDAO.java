package com.example.Task_3.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.Task_3.Model.Product;
import com.example.Task_3.Repository.ProductRepository;

@Component
public class ProductDAO {
    private final ProductRepository repository;

    ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    public Product saveProduct(Product product) {
        if (product.getPrice() == null || product.getPrice() < 0) {
            throw new IllegalArgumentException("Price must be valid");
        }
        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity must be valid");
        }
        product.setAvailability(product.getQuantity() > 0);
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product GetProductById(int id) {
        return repository.findById(id).get();
    }

    public Product updateProduct(int id, Product product) {
        if (product.getPrice() == null || product.getPrice() < 0) {
            throw new IllegalArgumentException("Price must be valid");
        }
        if (product.getQuantity() < 0) {
            throw new IllegalArgumentException("Quantity must be valid");
        }
        Product oldData = repository.findById(id).orElseThrow();
        oldData.setProductName(product.getProductName());
        oldData.setCategory(product.getCategory());
        oldData.setBrand(product.getBrand());
        oldData.setPrice(product.getPrice());
        oldData.setQuantity(product.getQuantity());
        oldData.setSupplierName(product.getSupplierName());
        oldData.setAvailability(product.getQuantity() > 0);
        return repository.save(oldData);
    }

    public void deleteProductById(int id) {
        repository.deleteById(id);
    }

    public List<Product> GetProductByCategory(String category) {
        return repository.findByCategory(category);
    }

    public List<Product> GetProductByBrand(String brand) {
        return repository.findByBrand(brand);
    }

    public List<Product> GetProductByLowStock(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    public List<Product> GetAvailableProducts() {
        return repository.findByAvailabilityTrue();
    }
}