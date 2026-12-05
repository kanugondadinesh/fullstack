package com.example.Task_3.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.servlet.mvc.condition.ProducesRequestCondition;

import com.example.Task_3.Model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByCategory(String category);

    List<Product> findByBrand(String brand);

    List<Product> findByQuantityLessThan(int quantity);

    List<Product> findByAvailabilityTrue();
}