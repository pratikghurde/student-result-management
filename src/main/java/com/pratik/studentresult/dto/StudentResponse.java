package com.pratik.studentresult.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponse {
    private Long id;
    private String name;
    private String email;
    private String rollNumber;
    private String department;
    private Integer semester;
}
