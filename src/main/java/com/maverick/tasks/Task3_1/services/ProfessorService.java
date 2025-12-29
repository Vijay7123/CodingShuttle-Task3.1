package com.maverick.tasks.Task3_1.services;

import com.maverick.tasks.Task3_1.dtos.ProfessorDTO;
import com.maverick.tasks.Task3_1.entities.Professor;
import com.maverick.tasks.Task3_1.entities.Subjects;
import com.maverick.tasks.Task3_1.repositories.ProfessorRepository;
import com.maverick.tasks.Task3_1.repositories.SubjectsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final SubjectsRepository subjectsRepository;

    public ProfessorDTO createProfessor(ProfessorDTO dto) {

        Professor professor = new Professor();
        professor.setTitle(dto.getTitle());

        Professor saved = professorRepository.save(professor);

        ProfessorDTO response = ProfessorDTO.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .build();
        return response;
    }

    public ProfessorDTO assignSubjects(Long professorId, List<Long> subjectIds) {

        Professor professor = professorRepository.findById(professorId)
                .orElseThrow(() -> new RuntimeException("Professor not found"));

        List<Subjects> subjects = subjectsRepository.findAllById(subjectIds);
        if (subjects.size() != subjectIds.size())
            throw new RuntimeException("Invalid subject ids");

        for (Subjects subject : subjects) {
            subject.setProfessor(professor);
        }

        subjectsRepository.saveAll(subjects);

        ProfessorDTO dto = ProfessorDTO
                .builder()
                .id(professor.getId())
                .title(professor.getTitle())
                .subjectIds(subjects.stream().map(Subjects::getId).toList())
                .build();

        return dto;
    }
}
