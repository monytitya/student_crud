package com.example.model_entity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model_entity.models.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}