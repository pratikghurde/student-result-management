package com.pratik.studentresult.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

@Entity
@Table(name = "results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many results belong to one student
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    // Many results belong to one subject
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Min(value = 0, message = "Marks cannot be negative")
    @Column(nullable = false)
    private Integer marksObtained;

    @Column(nullable = false)
    private String grade;

    @Column(nullable = false)
    private String status; // PASS / FAIL

    @Column(nullable = false)
    private String examYear;

    // Auto-calculate grade and status before saving
    @PrePersist
    @PreUpdate
    public void calculateGradeAndStatus() {
        if (subject != null && marksObtained != null) {
            int total = subject.getTotalMarks();
            int passing = subject.getPassingMarks();
            double percentage = ((double) marksObtained / total) * 100;

            this.status = marksObtained >= passing ? "PASS" : "FAIL";

            if (percentage >= 90) this.grade = "O";
            else if (percentage >= 75) this.grade = "A+";
            else if (percentage >= 60) this.grade = "A";
            else if (percentage >= 50) this.grade = "B";
            else if (percentage >= 40) this.grade = "C";
            else this.grade = "F";
        }
    }
}
