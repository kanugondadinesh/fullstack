package com.example.demo3.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class StudentEntity {
    @Id 
    private int id;
    private String name;
    private String dept;
    private int age;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDept() {
        return dept;
    }
    public void setDept(String dept) {
        this.dept = dept;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    
}
