package com.pratik.studentresult.controller;

import com.pratik.studentresult.dto.ReportResponse;
import com.pratik.studentresult.dto.ResultRequest;
import com.pratik.studentresult.dto.ResultResponse;
import com.pratik.studentresult.service.ResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;

    // POST /api/results — Enter marks for a student
    @PostMapping
    public ResponseEntity<ResultResponse> enterMarks(@Valid @RequestBody ResultRequest request) {
        ResultResponse response = resultService.enterMarks(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET /api/results — Get all results
    @GetMapping
    public ResponseEntity<List<ResultResponse>> getAllResults() {
        return ResponseEntity.ok(resultService.getAllResults());
    }

    // GET /api/results/student/{studentId} — Get results by student ID
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ResultResponse>> getResultsByStudentId(@PathVariable Long studentId) {
        return ResponseEntity.ok(resultService.getResultsByStudentId(studentId));
    }

    // GET /api/results/roll/{rollNumber} — Get results by roll number
    @GetMapping("/roll/{rollNumber}")
    public ResponseEntity<List<ResultResponse>> getResultsByRollNumber(@PathVariable String rollNumber) {
        return ResponseEntity.ok(resultService.getResultsByRollNumber(rollNumber));
    }

    // PUT /api/results/{resultId}/marks?newMarks=85 — Update marks
    @PutMapping("/{resultId}/marks")
    public ResponseEntity<ResultResponse> updateMarks(
            @PathVariable Long resultId,
            @RequestParam Integer newMarks) {
        return ResponseEntity.ok(resultService.updateMarks(resultId, newMarks));
    }

    // DELETE /api/results/{resultId} — Delete a result entry
    @DeleteMapping("/{resultId}")
    public ResponseEntity<String> deleteResult(@PathVariable Long resultId) {
        resultService.deleteResult(resultId);
        return ResponseEntity.ok("Result deleted successfully");
    }

    // GET /api/results/report/{studentId}?examYear=2024 — Full student report
    @GetMapping("/report/{studentId}")
    public ResponseEntity<ReportResponse> generateReport(
            @PathVariable Long studentId,
            @RequestParam String examYear) {
        return ResponseEntity.ok(resultService.generateReport(studentId, examYear));
    }
}
