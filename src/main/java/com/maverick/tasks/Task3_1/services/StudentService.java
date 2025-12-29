package com.maverick.tasks.Task3_1.services;

import com.maverick.tasks.Task3_1.dtos.StudentsDTO;
import com.maverick.tasks.Task3_1.entities.AdmissionRecord;
import com.maverick.tasks.Task3_1.entities.Professor;
import com.maverick.tasks.Task3_1.entities.Students;
import com.maverick.tasks.Task3_1.entities.Subjects;
import com.maverick.tasks.Task3_1.repositories.ProfessorRepository;
import com.maverick.tasks.Task3_1.repositories.StudentsRepository;
import com.maverick.tasks.Task3_1.repositories.SubjectsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentsRepository studentsRepository;
    private final ProfessorRepository professorRepository;
    private final SubjectsRepository subjectsRepository;

    // 1️⃣ CREATE STUDENT + ADMISSION
    public StudentsDTO createStudent(StudentsDTO dto, Integer fees) {

        Students student = Students.builder()
                .name(dto.getName())
                .professors(new ArrayList<>())  // Initialize empty list
                .subjects(new ArrayList<>())    // Initialize empty list
                .build();

        if (fees != null) {
            AdmissionRecord record = new AdmissionRecord();
            record.setFees(fees);
            record.setStudents(student);
            student.setAdmissionRecord(record);
        }

        Students saved = studentsRepository.save(student);

        return mapToDTO(saved);
    }

    // 2️⃣ ASSIGN PROFESSORS TO STUDENT
    public StudentsDTO assignProfessors(Long studentId, List<Long> professorIds) {

        Students student = studentsRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Professor> professors = professorRepository.findAllById(professorIds);
        if (professors.size() != professorIds.size())
            throw new RuntimeException("Invalid professor ids");

        student.setProfessors(professors);

        return mapToDTO(student);
    }

    // 3️⃣ ASSIGN SUBJECTS TO STUDENT (BUSINESS RULE HERE)
    public StudentsDTO assignSubjects(Long studentId, List<Long> subjectIds) {

        Students student = studentsRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Subjects> subjects = subjectsRepository.findAllById(subjectIds);
        if (subjects.size() != subjectIds.size())
            throw new RuntimeException("Invalid subject ids");

        // 🔥 CRITICAL RULE
        for (Subjects subject : subjects) {
            if (subject.getProfessor() == null)
                throw new RuntimeException(
                        "Subject " + subject.getId() + " has no professor assigned");
        }

        student.setSubjects(subjects);

        return mapToDTO(student);
    }

    // 🔁 COMMON MAPPER
    private StudentsDTO mapToDTO(Students student) {
        StudentsDTO dto = new StudentsDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        
        // Handle null collections safely
        dto.setProfessorIds(
                student.getProfessors() != null 
                    ? student.getProfessors().stream().map(Professor::getId).toList()
                    : new ArrayList<>());
        
        dto.setSubjectIds(
                student.getSubjects() != null 
                    ? student.getSubjects().stream().map(Subjects::getId).toList()
                    : new ArrayList<>());
        
        dto.setAdmissionRecordId(
                student.getAdmissionRecord() != null
                        ? student.getAdmissionRecord().getId()
                        : null);
        return dto;
    }
}

