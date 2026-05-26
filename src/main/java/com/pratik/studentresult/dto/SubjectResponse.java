package com.pratik.studentresult.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubjectResponse {
    private Long id;
    private String name;
    private String subjectCode;
    private Integer totalMarks;
    private Integer passingMarks;
}
