package com.maverick.tasks.Task3_1.repositories;

import com.maverick.tasks.Task3_1.entities.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {
}