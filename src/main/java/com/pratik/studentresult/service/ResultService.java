package com.pratik.studentresult.service;

import com.pratik.studentresult.dto.ReportResponse;
import com.pratik.studentresult.dto.ResultRequest;
import com.pratik.studentresult.dto.ResultResponse;
import com.pratik.studentresult.entity.Result;
import com.pratik.studentresult.entity.Student;
import com.pratik.studentresult.entity.Subject;
import com.pratik.studentresult.exception.ResourceNotFoundException;
import com.pratik.studentresult.repository.ResultRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResultService {

    private final ResultRepository resultRepository;
    private final StudentService studentService;
    private final SubjectService subjectService;

    // ── Enter marks for a student in a subject ─────────────────────────────
    public ResultResponse enterMarks(ResultRequest request) {
        Student student = studentService.getStudentEntityById(request.getStudentId());
        Subject subject = subjectService.getSubjectEntityById(request.getSubjectId());

        if (request.getMarksObtained() > subject.getTotalMarks()) {
            throw new IllegalArgumentException(
                "Marks obtained (" + request.getMarksObtained() + ") cannot exceed total marks (" + subject.getTotalMarks() + ")"
            );
        }

        Result result = Result.builder()
                .student(student)
                .subject(subject)
                .marksObtained(request.getMarksObtained())
                .examYear(request.getExamYear())
                .grade("")    // will be set by @PrePersist
                .status("")   // will be set by @PrePersist
                .build();

        Result saved = resultRepository.save(result);
        log.info("Result entered for student: {} in subject: {}", student.getName(), subject.getName());
        return mapToResponse(saved);
    }

    // ── Get all results ────────────────────────────────────────────────────
    public List<ResultResponse> getAllResults() {
        return resultRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ── Get results by student ID ──────────────────────────────────────────
    public List<ResultResponse> getResultsByStudentId(Long studentId) {
        // Verify student exists
        studentService.getStudentEntityById(studentId);
        return resultRepository.findByStudentId(studentId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ── Get results by roll number ─────────────────────────────────────────
    public List<ResultResponse> getResultsByRollNumber(String rollNumber) {
        return resultRepository.findByStudentRollNumber(rollNumber)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ── Update marks ───────────────────────────────────────────────────────
    public ResultResponse updateMarks(Long resultId, Integer newMarks) {
        Result result = resultRepository.findById(resultId)
                .orElseThrow(() -> new ResourceNotFoundException("Result", "id", resultId));

        if (newMarks > result.getSubject().getTotalMarks()) {
            throw new IllegalArgumentException("Marks exceed total marks for this subject");
        }

        result.setMarksObtained(newMarks);
        Result updated = resultRepository.save(result); // triggers @PreUpdate for grade recalculation
        log.info("Marks updated for result ID: {}", resultId);
        return mapToResponse(updated);
    }

    // ── Delete result ──────────────────────────────────────────────────────
    public void deleteResult(Long resultId) {
        if (!resultRepository.existsById(resultId)) {
            throw new ResourceNotFoundException("Result", "id", resultId);
        }
        resultRepository.deleteById(resultId);
        log.info("Result deleted: ID {}", resultId);
    }

    // ── Generate full report for a student ────────────────────────────────
    public ReportResponse generateReport(Long studentId, String examYear) {
        Student student = studentService.getStudentEntityById(studentId);

        List<Result> results = resultRepository.findByStudentIdAndExamYear(studentId, examYear);

        if (results.isEmpty()) {
            throw new ResourceNotFoundException(
                "No results found for student ID " + studentId + " in year " + examYear
            );
        }

        int totalObtained = results.stream().mapToInt(Result::getMarksObtained).sum();
        int totalPossible = results.stream().mapToInt(r -> r.getSubject().getTotalMarks()).sum();
        double percentage = totalPossible > 0 ? ((double) totalObtained / totalPossible) * 100 : 0;
        String overallResult = results.stream().anyMatch(r -> "FAIL".equals(r.getStatus())) ? "FAIL" : "PASS";

        List<ResultResponse> subjectResults = results.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

        return ReportResponse.builder()
                .studentName(student.getName())
                .rollNumber(student.getRollNumber())
                .department(student.getDepartment())
                .semester(student.getSemester())
                .examYear(examYear)
                .totalMarksObtained(totalObtained)
                .totalPossibleMarks(totalPossible)
                .percentage(Math.round(percentage * 100.0) / 100.0)
                .overallResult(overallResult)
                .subjectResults(subjectResults)
                .build();
    }

    // ── Mapper ─────────────────────────────────────────────────────────────
    private ResultResponse mapToResponse(Result result) {
        return ResultResponse.builder()
                .id(result.getId())
                .studentName(result.getStudent().getName())
                .rollNumber(result.getStudent().getRollNumber())
                .subjectName(result.getSubject().getName())
                .subjectCode(result.getSubject().getSubjectCode())
                .marksObtained(result.getMarksObtained())
                .totalMarks(result.getSubject().getTotalMarks())
                .grade(result.getGrade())
                .status(result.getStatus())
                .examYear(result.getExamYear())
                .build();
    }
}
