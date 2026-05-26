package com.pratik.studentresult.service;

import com.pratik.studentresult.dto.StudentRequest;
import com.pratik.studentresult.dto.StudentResponse;
import com.pratik.studentresult.entity.Student;
import com.pratik.studentresult.exception.DuplicateResourceException;
import com.pratik.studentresult.exception.ResourceNotFoundException;
import com.pratik.studentresult.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;

    // ── Enroll a new student ───────────────────────────────────────────────
    public StudentResponse enrollStudent(StudentRequest request) {
        log.debug("Enrolling student with roll number: {}", request.getRollNumber());

        if (studentRepository.existsByRollNumber(request.getRollNumber())) {
            throw new DuplicateResourceException("Student", "rollNumber", request.getRollNumber());
        }
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Student", "email", request.getEmail());
        }

        Student student = Student.builder()
                .name(request.getName())
                .email(request.getEmail())
                .rollNumber(request.getRollNumber())
                .department(request.getDepartment())
                .semester(request.getSemester())
                .build();

        Student saved = studentRepository.save(student);
        log.info("Student enrolled successfully with ID: {}", saved.getId());
        return mapToResponse(saved);
    }

    // ── Get all students ───────────────────────────────────────────────────
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ── Get student by ID ──────────────────────────────────────────────────
    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
        return mapToResponse(student);
    }

    // ── Get student by roll number ─────────────────────────────────────────
    public StudentResponse getStudentByRollNumber(String rollNumber) {
        Student student = studentRepository.findByRollNumber(rollNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "rollNumber", rollNumber));
        return mapToResponse(student);
    }

    // ── Get students by department ─────────────────────────────────────────
    public List<StudentResponse> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ── Update student ─────────────────────────────────────────────────────
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDepartment(request.getDepartment());
        student.setSemester(request.getSemester());

        Student updated = studentRepository.save(student);
        log.info("Student updated: ID {}", id);
        return mapToResponse(updated);
    }

    // ── Delete student ─────────────────────────────────────────────────────
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student", "id", id);
        }
        studentRepository.deleteById(id);
        log.info("Student deleted: ID {}", id);
    }

    // ── Internal entity fetch (used by other services) ─────────────────────
    public Student getStudentEntityById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
    }

    // ── Mapper ─────────────────────────────────────────────────────────────
    private StudentResponse mapToResponse(Student student) {
        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .rollNumber(student.getRollNumber())
                .department(student.getDepartment())
                .semester(student.getSemester())
                .build();
    }
}
