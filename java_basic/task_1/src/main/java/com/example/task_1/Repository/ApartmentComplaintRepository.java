// ApartmentComplaintRepository.java
package com.example.task_1.Repository;

import com.example.task_1.Model.ApartmentComplaint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApartmentComplaintRepository extends JpaRepository<ApartmentComplaint, Long> {
}