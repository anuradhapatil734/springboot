package com.crud1.crud1.services.impl;

import com.crud1.crud1.entities.Product;
import com.crud1.crud1.entities.Student;
import com.crud1.crud1.repositories.StudentRepository;
import com.crud1.crud1.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;


    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();

    }

    @Override
    public Student getStudentById(long id) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if(optionalStudent.isPresent()) {
            return optionalStudent.get();
        }
        return null;

    }



    @Override
    public Student updateStudent(Student student) {
        Optional<Student> s1= studentRepository.findById(student.getId());
        if(s1.isPresent()){
            s1.get().setId(student.getId());
            s1.get().setStudentName(student.getStudentName());
            s1.get().setAddress(student.getAddress());
            s1.get().setEmail(student.getEmail());
            s1.get().setPassword(student.getPassword());

            return studentRepository.save(s1.get());
        }

        return null;
    }

    @Override
    public boolean deleteStudent(long id) {

        Optional<Student> byId= studentRepository.findById(id);
        if(byId.isPresent()){
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
