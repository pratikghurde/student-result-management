package com.pratik.studentresult.dto;

import lombok.*;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {
    private int statusCode;
    private String message;
    private String timestamp;
    private Map<String, String> fieldErrors; // for validation errors
}
