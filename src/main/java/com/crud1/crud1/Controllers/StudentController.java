package com.crud1.crud1.Controllers;

import com.crud1.crud1.entities.Product;
import com.crud1.crud1.entities.Student;
import com.crud1.crud1.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin("*")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("create-student")
    public Student createStudent( @RequestBody Student student) {
        return studentService.createStudent(student);
    }

    @GetMapping("/all-student")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

        @GetMapping("/student-id/{id}")
        public ResponseEntity<?> getStudentById(@PathVariable ("id")Long id){
        Student studentById = studentService.getStudentById(id);
        if (studentById != null)
        {
        return ResponseEntity.ok().body(studentById);
        }
            return ResponseEntity.ok("Student not found");
        }

        @PutMapping("/update-student")
        public  Student updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
        }
        @DeleteMapping("student-delete/{id}")
        public boolean deleteStudent(@PathVariable ("id")Long id){
        return studentService.deleteStudent(id);
        }


}
