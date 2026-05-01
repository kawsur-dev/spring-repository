package com.exmple.repositorydemo.repository;

import com.exmple.repositorydemo.domain.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepository {

    Student save(Student student);

    List<Student> findAll();

    Optional<Student> findById(Long id);

    int update(Student student);

    int deleteById(Long id);
}