package com.example.college_crud.repository;

import com.example.college_crud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository

public interface StudentRepository extends JpaRepository<Student, UUID> {
}
