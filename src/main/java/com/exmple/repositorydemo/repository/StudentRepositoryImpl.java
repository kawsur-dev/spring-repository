package com.exmple.repositorydemo.repository;

import com.exmple.repositorydemo.domain.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Student save(Student student) {
        String sql = "INSERT INTO students (id, name, cgpa) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                student.getId(),
                student.getName(),
                student.getCgpa());
        return student;
    }

    @Override
    public List<Student> findAll() {
        String sql = "SELECT id, name, cgpa FROM students";
        return jdbcTemplate.query(sql, new StudentRowMapper());
    }

    @Override
    public Optional<Student> findById(Long id) {
        String sql = "SELECT id, name, cgpa FROM students WHERE student_id = ?";
        List<Student> list = jdbcTemplate.query(sql, new StudentRowMapper(), id);
        return list.stream().findFirst();
    }

    @Override
    public int update(Student student) {
        String sql = "UPDATE students SET name = ?, cgpa = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
                student.getName(),
                student.getCgpa(),
                student.getId());
    }

    @Override
    public int deleteById(Long id) {
        String sql = "DELETE FROM students WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}