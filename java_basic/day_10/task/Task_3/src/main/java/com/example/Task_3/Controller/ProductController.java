package com.example.Task_3.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_3.Model.Product;
import com.example.Task_3.services.ProductServices;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/products")
public class ProductController {
    public final ProductServices services;

    ProductController(ProductServices services) {
        this.services = services;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return services.saveProd(product);
    }

    @GetMapping
    public List<Product> getALL() {
        return services.getAllProd();
    }

    @GetMapping("/{id}")
    public Product getProdById(@PathVariable("id") int id) {
        return services.getProdById(id);
    }

    @PutMapping("/{id}")
    public Product updateProd(@PathVariable("id") int id, @RequestBody Product product) {
        return services.updateProdu(id, product);
    }

    @DeleteMapping("/{id}")
    public void delProdById(@PathVariable("id") int id) {
        services.deleteProdById(id);
    }

    @GetMapping("/category/{category}")
    public List<Product> GetByCategory(@PathVariable("category") String category) {
        return services.GetProductByCat(category);
    }

    @GetMapping("/brand/{brand}")
    public List<Product> GetByBrand(@PathVariable("brand") String brand) {
        return services.GetProductByBr(brand);
    }

    @GetMapping("/low-stock/{quantity}")
    public List<Product> GetByLowStock(@PathVariable("quantity") int quantity) {
        return services.GetProductByLowStock(quantity);
    }

    @GetMapping("/available")
    public List<Product> GetByAvailable() {
        return services.GetAvailableProduct();
    }
}