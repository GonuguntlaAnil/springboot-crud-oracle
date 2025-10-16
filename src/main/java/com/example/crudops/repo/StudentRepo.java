package com.example.crudops.repo;

import com.example.crudops.entity.Student;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface StudentRepo extends CrudRepository<Student, Integer> {
    @Override
    Optional<Student> findById(Integer integer);
}
