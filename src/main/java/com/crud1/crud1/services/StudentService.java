package com.crud1.crud1.services;

import com.crud1.crud1.entities.Product;
import com.crud1.crud1.entities.Student;

import java.util.List;

public interface StudentService {
    Student createStudent(Student student);

    List<Student> getAllStudents();

 Student getStudentById(long id);

  Student updateStudent(Student student);

   boolean deleteStudent(long id);

}
