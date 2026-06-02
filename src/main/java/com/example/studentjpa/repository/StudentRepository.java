package com.example.studentjpa.repository;

import com.example.studentjpa.entity.Student;
import com.example.studentjpa.entity.StudentStatus;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    List<Student> findByStatus(StudentStatus status);

    List<Student> findByNameContainingIgnoreCase(String name);

    @Query(
            "SELECT s FROM Student s WHERE s.age > :age"
    )
    List<Student> getStudentsGreaterThanAge(
            @Param("age") int age
    );

    @Query(
            value = "SELECT * FROM students WHERE age >= :age",
            nativeQuery = true
    )
    List<Student> getStudentsUsingNativeQuery(
            @Param("age") int age
    );
}