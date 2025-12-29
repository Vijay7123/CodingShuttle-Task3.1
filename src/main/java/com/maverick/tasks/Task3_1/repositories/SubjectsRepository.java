package com.maverick.tasks.Task3_1.repositories;

import com.maverick.tasks.Task3_1.entities.Subjects;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectsRepository extends JpaRepository<Subjects, Long> {
}