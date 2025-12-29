package com.maverick.tasks.Task3_1.repositories;

import com.maverick.tasks.Task3_1.entities.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}