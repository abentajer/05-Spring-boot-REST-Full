package com.university._5springbootrestfull.controller;

import com.university._5springbootrestfull.entity.Student;
import com.university._5springbootrestfull.service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private StudentServiceImpl studentService;

    @Autowired
    public StudentRestController(StudentServiceImpl theStudentService) {
        studentService = theStudentService;
    }

    // 1. GET /students - Return list of all students
    @GetMapping("/students")
    public List<Student> findAll() {
        return studentService.findAll();
    }

    // 2. GET /students/{studentId} - Return single student
    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId) {
        Student theStudent = studentService.findById(studentId);

        if (theStudent == null) {
            throw new RuntimeException("Student id not found - " + studentId);
        }
        return theStudent;
    }

    // 3. POST /students - Create a new student
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student theStudent) {
        // Force ID to 0 just in case they pass an ID in JSON.
        // This forces a save of new item instead of update.
        theStudent.setId(0);

        Student dbStudent = studentService.save(theStudent);
        return dbStudent;
    }

    // 4. PUT /students - Update an existing student
    @PutMapping("/students")
    public Student updateStudent(@RequestBody Student theStudent) {
        // Since ID is likely provided in JSON, merge() will update the existing row
        Student dbStudent = studentService.save(theStudent);
        return dbStudent;
    }

    // 5. DELETE /students/{studentId} - Delete student
    @DeleteMapping("/students/{studentId}")
    public String deleteStudent(@PathVariable int studentId) {
        Student tempStudent = studentService.findById(studentId);

        if (tempStudent == null) {
            throw new RuntimeException("Student id not found - " + studentId);
        }

        studentService.deleteById(studentId);

        return "Deleted student id - " + studentId;
    }

    // DELETE /api/students
    // Deletes ALL students in the database
    @DeleteMapping("/students")
    public String deleteAll() {
        int numRowsDeleted = studentService.deleteAll();
        return "Deleted all students. Count: " + numRowsDeleted;
    }
}
