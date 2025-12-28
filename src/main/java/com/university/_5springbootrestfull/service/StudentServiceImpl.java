package com.university._5springbootrestfull.service;

import com.university._5springbootrestfull.dao.StudentDAO;
import com.university._5springbootrestfull.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl {

    private StudentDAO studentDAO;

    @Autowired
    public StudentServiceImpl(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public List<Student> findAll() {
        return studentDAO.findAll();
    }

    public Student findById(int theId) {
        return studentDAO.findById(theId);
    }

    @Transactional // Critical Starts/Commits the transaction automatically.
    public Student save(Student theStudent) {
        return studentDAO.save(theStudent);
    }

    @Transactional // Critical it is needed for Delete/Update operations.
    public void deleteById(int theId) {
        studentDAO.deleteById(theId);
    }

    @Transactional
    public int deleteAll() {
        return studentDAO.deleteAll();
    }
}
