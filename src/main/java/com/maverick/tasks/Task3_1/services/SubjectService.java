package com.maverick.tasks.Task3_1.services;

import com.maverick.tasks.Task3_1.dtos.StudentsDTO;
import com.maverick.tasks.Task3_1.dtos.SubjectsDTO;
import com.maverick.tasks.Task3_1.entities.Professor;
import com.maverick.tasks.Task3_1.entities.Students;
import com.maverick.tasks.Task3_1.entities.Subjects;
import com.maverick.tasks.Task3_1.repositories.ProfessorRepository;
import com.maverick.tasks.Task3_1.repositories.StudentsRepository;
import com.maverick.tasks.Task3_1.repositories.SubjectsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class SubjectService {

    private final SubjectsRepository subjectsRepository;
    private final ProfessorRepository professorRepository;

    public SubjectsDTO createSubject(SubjectsDTO dto) {

        Professor professor = professorRepository.findById(dto.getProfessorId())
                .orElseThrow(() -> new RuntimeException("Professor not found"));

        Subjects subject = Subjects.builder()
                .title(dto.getTitle())
                .professor(professor)
                .build();

        Subjects saved = subjectsRepository.save(subject);

        SubjectsDTO response = SubjectsDTO.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .professorId(saved.getProfessor().getId())
                .build();

        return response;
    }
}
