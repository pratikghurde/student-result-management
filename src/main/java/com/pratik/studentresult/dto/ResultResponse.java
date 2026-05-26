package com.pratik.studentresult.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResultResponse {
    private Long id;
    private String studentName;
    private String rollNumber;
    private String subjectName;
    private String subjectCode;
    private Integer marksObtained;
    private Integer totalMarks;
    private String grade;
    private String status;
    private String examYear;
}
