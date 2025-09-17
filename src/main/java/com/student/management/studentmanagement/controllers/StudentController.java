package com.student.management.studentmanagement.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.studentmanagement.models.Student;
import com.student.management.studentmanagement.models.User;
import com.student.management.studentmanagement.repositories.StudentRepository;
import com.student.management.studentmanagement.repositories.UserRepository;
import com.student.management.studentmanagement.services.StudentService;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {
    @Autowired
    StudentService studentService;
    @Autowired
    StudentRepository studentRepository;
    @Autowired
    UserRepository userRepository;

    @RequestMapping("/login")
    public String Login()
    {
        return "Login page";
    }
    @PostMapping("/loginAuth")
    public ResponseEntity<String> login(@RequestBody User user) {
        Optional<User> foundUser = userRepository.findByUsernameAndPassword(user.getUsername(), user.getPassword());

        if (foundUser.isPresent()) {
            return ResponseEntity.ok("SUCCESS");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("INVALID CREDENTIALS");
        }
    }
    @PostMapping("/studentAdd")
    public String addStudent(@Valid @RequestBody Student student) {
        studentService.addStudent(student);
        return "Student Enrolled Successfully...";
    }
    // @GetMapping("/all")
    // public List<Student> getAllStudents() {
    //     return studentService.getAllStudents();
    // }
    @GetMapping("/all")
    public Page<Student> getAllStudents(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "5") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(pageable);
    }
    //Get Single student
    @GetMapping("/singleStudent/{id}")
    public Student getSingleStudent(@PathVariable int id) {
        
        return studentService.getSingleStudent(id);
    }
    
    // ✅ Update student
    @PutMapping("updatestudent/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student studentDetails) {
        Student student = studentService.getSingleStudent(id);
        student.setStudentFullName(studentDetails.getStudentFullName());
        student.setStudentEmail(studentDetails.getStudentEmail());
        student.setStudentAge(studentDetails.getStudentAge());
        student.setStudentCollageName(studentDetails.getStudentCollageName());
        student.setStudentCourse(studentDetails.getStudentCourse());
        student.setStudentBatchNumber(studentDetails.getStudentBatchNumber());
        student.setStudentBatchMode(studentDetails.getStudentBatchMode());
        student.setStudentFeesPaid(studentDetails.getStudentFeesPaid());

        return studentRepository.save(student);
    }

    // ✅ Delete student
    @DeleteMapping("deletestudent/{id}")
    public void deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
}
}
