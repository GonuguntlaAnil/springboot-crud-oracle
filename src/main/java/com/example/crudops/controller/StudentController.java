package com.example.crudops.controller;

import com.example.crudops.entity.Student;
import com.example.crudops.repo.StudentRepo;
import com.example.crudops.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping("/allStudents")
    public List<Student> getStudents(){
        return studentService.getAllStudents();
    }@GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id){
        return studentService.getStudentById(id);
    }
    @PostMapping("/save")
    public Student saveStudent(@RequestBody Student student){
        return studentService.saveStudent(student);
    }
}
