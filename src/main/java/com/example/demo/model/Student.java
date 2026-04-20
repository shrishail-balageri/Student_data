package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
@Data
@Entity
@Table(name = "students")
public class Student {

    @Id
    private int id;

    private String name;

    private String className;

    // Constructors
    public Student() {}

    public Student(String name, String className) {
        this.name = name;
        this.className = className;
    }

    // Getters and Setters
}