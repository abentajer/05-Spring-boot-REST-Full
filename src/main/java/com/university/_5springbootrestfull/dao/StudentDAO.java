package com.university._5springbootrestfull.dao;

import com.university._5springbootrestfull.entity.Student;

import java.util.List;

public interface StudentDAO {

    List<Student> findAll();
    Student findById(int theId);
    Student save(Student theStudent); // Handles both Create (Insert) and Update
    void deleteById(int theId);
    int deleteAll();
}
