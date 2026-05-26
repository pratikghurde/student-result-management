package com.pratik.studentresult.service;

import com.pratik.studentresult.dto.SubjectRequest;
import com.pratik.studentresult.dto.SubjectResponse;
import com.pratik.studentresult.entity.Subject;
import com.pratik.studentresult.exception.DuplicateResourceException;
import com.pratik.studentresult.exception.ResourceNotFoundException;
import com.pratik.studentresult.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SubjectService {

    private final SubjectRepository subjectRepository;

    // ── Add a new subject ──────────────────────────────────────────────────
    public SubjectResponse addSubject(SubjectRequest request) {
        if (subjectRepository.existsBySubjectCode(request.getSubjectCode())) {
            throw new DuplicateResourceException("Subject", "subjectCode", request.getSubjectCode());
        }
        if (request.getPassingMarks() >= request.getTotalMarks()) {
            throw new IllegalArgumentException("Passing marks must be less than total marks");
        }

        Subject subject = Subject.builder()
                .name(request.getName())
                .subjectCode(request.getSubjectCode())
                .totalMarks(request.getTotalMarks())
                .passingMarks(request.getPassingMarks())
                .build();

        Subject saved = subjectRepository.save(subject);
        log.info("Subject added: {} ({})", saved.getName(), saved.getSubjectCode());
        return mapToResponse(saved);
    }

    // ── Get all subjects ───────────────────────────────────────────────────
    public List<SubjectResponse> getAllSubjects() {
        return subjectRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ── Get subject by ID ──────────────────────────────────────────────────
    public SubjectResponse getSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject", "id", id));
        return mapToResponse(subject);
    }

    // ── Update subject ─────────────────────────────────────────────────────
    public SubjectResponse updateSubject(Long id, SubjectRequest request) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject", "id", id));

        subject.setName(request.getName());
        subject.setTotalMarks(request.getTotalMarks());
        subject.setPassingMarks(request.getPassingMarks());

        Subject updated = subjectRepository.save(subject);
        return mapToResponse(updated);
    }

    // ── Delete subject ─────────────────────────────────────────────────────
    public void deleteSubject(Long id) {
        if (!subjectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Subject", "id", id);
        }
        subjectRepository.deleteById(id);
        log.info("Subject deleted: ID {}", id);
    }

    // ── Internal entity fetch ──────────────────────────────────────────────
    public Subject getSubjectEntityById(Long id) {
        return subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject", "id", id));
    }

    // ── Mapper ─────────────────────────────────────────────────────────────
    private SubjectResponse mapToResponse(Subject subject) {
        return SubjectResponse.builder()
                .id(subject.getId())
                .name(subject.getName())
                .subjectCode(subject.getSubjectCode())
                .totalMarks(subject.getTotalMarks())
                .passingMarks(subject.getPassingMarks())
                .build();
    }
}
