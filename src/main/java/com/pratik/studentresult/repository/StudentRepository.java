package com.pratik.studentresult.repository;

import com.pratik.studentresult.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByRollNumber(String rollNumber);

    Optional<Student> findByEmail(String email);

    List<Student> findByDepartment(String department);

    List<Student> findBySemester(Integer semester);

    boolean existsByRollNumber(String rollNumber);

    boolean existsByEmail(String email);
}
