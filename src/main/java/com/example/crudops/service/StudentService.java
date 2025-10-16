package com.example.crudops.service;

import com.example.crudops.entity.Student;
import com.example.crudops.repo.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepo studentRepo;
    public Student getStudentById(int id){
        return studentRepo.findById(id).orElse(null);
    }public Student saveStudent(Student student){
        return studentRepo.save(student);
    }
    public List<Student> getAllStudents(){
        return (List<Student>) studentRepo.findAll();
    }

}
