package com.student.management.studentmanagement.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.student.management.studentmanagement.models.Student;
import com.student.management.studentmanagement.repositories.StudentRepository;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;
    //Add Student
    public String addStudent(Student student)
    {
        studentRepository.save(student);
        return "Student Added";   
    }
    //Get all Students
    public List<Student> getAllStudents() {
        return (List<Student>)studentRepository.findAll();
    }
    //Get Single Student
    public Student getSingleStudent(int id) {
    return studentRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
}
    //Update Student
    //Delete Student
    public void deleteStudent(int id)
    {
        studentRepository.deleteById(id);
    }
}
