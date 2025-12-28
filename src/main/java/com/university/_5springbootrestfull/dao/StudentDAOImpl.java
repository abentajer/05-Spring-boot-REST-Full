package com.university._5springbootrestfull.dao;

import com.university._5springbootrestfull.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // Marks this as a DAO component so Spring can inject it
public class StudentDAOImpl implements StudentDAO {

    @PersistenceContext
    private EntityManager em;

    /**
     * Or you can use
     * // Set up constructor injection
     *     @Autowired // Optional in newer Spring versions
     *     public StudentDAOImpl(EntityManager theEntityManager) {
     *         this.entityManager = theEntityManager;
     *     }
     */

    @Override
    public List<Student> findAll() {
        // Create a Query (Using JPQL, not SQL)
        TypedQuery<Student> theQuery =
                em.createQuery("FROM Student", Student.class);

        // Execute query and get result list
        return theQuery.getResultList();
    }

    @Override
    public Student findById(int theId) {
        // Get student using the primary key
        return em.find(Student.class, theId);
    }

    @Override
    public Student save(Student theStudent) {
        // If id == 0, it inserts. If id > 0, it updates.
        // merge() handles both scenarios.
        Student dbStudent = em.merge(theStudent);

        // Return the saved entity (it has the updated ID now)
        return dbStudent;
    }

    @Override
    public void deleteById(int theId) {
        // 1. Find the student
        Student theStudent = em.find(Student.class, theId);

        // 2. Remove the student
        em.remove(theStudent);
    }

    @Override
    public int deleteAll() {
        return em.createQuery("delete from Student").executeUpdate();
    }
}
