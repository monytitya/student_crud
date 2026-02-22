package com.example.model_entity.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model_entity.models.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @PersistenceContext
    private EntityManager entityManager;

    // CREATE
    @PostMapping
    @Transactional
    public Student create(@RequestBody Student student) {
        entityManager.persist(student);
        return student;
    }

    // GET ALL
    @GetMapping
    public List<Student> getAll() {
        return entityManager
                .createQuery("SELECT s FROM Student s", Student.class)
                .getResultList();
    }

    // UPDATE
    @PutMapping("/{id}")
    @Transactional
    public Student update(@PathVariable Long id, @RequestBody Student updatedStudent) {

        Student student = entityManager.find(Student.class, id);

        if (student == null) {
            return null;
        }
        student.setName(updatedStudent.getName());
        student.setGender(updatedStudent.getGender());
        student.setEmail(updatedStudent.getEmail());
        student.setPhone(updatedStudent.getPhone());
        student.setAddress(updatedStudent.getAddress());

        entityManager.merge(student);

        return student;
    }

    // DELETE
    @DeleteMapping("/{id}")
    @Transactional
    public String delete(@PathVariable Long id) {

        Student student = entityManager.find(Student.class, id);

        if (student == null) {
            return "Student not found";
        }

        entityManager.remove(student);

        return "Student deleted successfully";
    }
}