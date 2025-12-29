package com.maverick.tasks.Task3_1.repositories;

import com.maverick.tasks.Task3_1.entities.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentsRepository extends JpaRepository<Students, Long> {
}