package com.student.management.studentmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.student.management.studentmanagement.models.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{
    
}
