package com.pratik.studentresult.controller;

import com.pratik.studentresult.dto.SubjectRequest;
import com.pratik.studentresult.dto.SubjectResponse;
import com.pratik.studentresult.service.SubjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    // POST /api/subjects — Add a new subject
    @PostMapping
    public ResponseEntity<SubjectResponse> addSubject(@Valid @RequestBody SubjectRequest request) {
        SubjectResponse response = subjectService.addSubject(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET /api/subjects — Get all subjects
    @GetMapping
    public ResponseEntity<List<SubjectResponse>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    // GET /api/subjects/{id} — Get subject by ID
    @GetMapping("/{id}")
    public ResponseEntity<SubjectResponse> getSubjectById(@PathVariable Long id) {
        return ResponseEntity.ok(subjectService.getSubjectById(id));
    }

    // PUT /api/subjects/{id} — Update subject
    @PutMapping("/{id}")
    public ResponseEntity<SubjectResponse> updateSubject(
            @PathVariable Long id,
            @Valid @RequestBody SubjectRequest request) {
        return ResponseEntity.ok(subjectService.updateSubject(id, request));
    }

    // DELETE /api/subjects/{id} — Delete subject
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return ResponseEntity.ok("Subject deleted successfully");
    }
}
