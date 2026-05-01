package com.exmple.repositorydemo.service;

import com.exmple.repositorydemo.domain.Student;
import com.exmple.repositorydemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> getById(Long id) {
        return studentRepository.findById(id);
    }

    public int update(Student student) {
        return studentRepository.update(student);
    }

    public int delete(Long id) {
        return studentRepository.deleteById(id);
    }
}