package com.example.Testing.service;

import com.example.Testing.entitie.Student;
import com.example.Testing.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class StudentService {
    @Autowired
    private StudentRepo studentRepo;

    public Student studentSave(Student student){
        System.out.println("message of data"+student);
        return studentRepo.save(student);
    }
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
    public Student getStudentById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }
    public Student updateStudent(Long id, Student student) {
        Student existing = studentRepo.findById(id).orElse(null);

        if (existing != null) {

            if (student.getName() != null) {
                existing.setName(student.getName());
            }

            if (student.getAddress() != null) {
                existing.setAddress(student.getAddress());
            }

            return studentRepo.save(existing);
        }
        return null;
    }
    public boolean deleteStudent(Long id) {
        if (studentRepo.existsById(id)) {
            studentRepo.deleteById(id);
            return true;
        }
        return false;
    }

}
