package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentRequest;
import com.example.studentmanagement.entity.Student;
import java.util.List;

public interface StudentService {
    Student createStudent(StudentRequest request);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, StudentRequest request);
    void deleteStudent(Long id);
}
