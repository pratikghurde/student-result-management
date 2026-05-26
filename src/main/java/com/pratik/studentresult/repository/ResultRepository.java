package com.pratik.studentresult.repository;

import com.pratik.studentresult.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByStudentId(Long studentId);

    List<Result> findBySubjectId(Long subjectId);

    List<Result> findByStudentRollNumber(String rollNumber);

    List<Result> findByStatus(String status);

    // Calculate total marks obtained by a student
    @Query("SELECT SUM(r.marksObtained) FROM Result r WHERE r.student.id = :studentId")
    Integer getTotalMarksByStudentId(@Param("studentId") Long studentId);

    // Get all results for a student in a given year
    List<Result> findByStudentIdAndExamYear(Long studentId, String examYear);
}
