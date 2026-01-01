package com.example.Testing.repository;


import com.example.Testing.entitie.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {

}
