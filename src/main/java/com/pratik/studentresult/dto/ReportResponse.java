package com.pratik.studentresult.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponse {
    private String studentName;
    private String rollNumber;
    private String department;
    private Integer semester;
    private String examYear;
    private Integer totalMarksObtained;
    private Integer totalPossibleMarks;
    private Double percentage;
    private String overallResult; // PASS / FAIL
    private List<ResultResponse> subjectResults;
}
