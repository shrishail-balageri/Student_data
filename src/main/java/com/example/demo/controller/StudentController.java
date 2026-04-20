package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    @GetMapping("/get/{id}")
    public Student GetStudent(@PathVariable int id){
        return service.getstudent(id);
    }
    @GetMapping("/check")
    public String check() {
        return "NEW CODE";
    }
    
}