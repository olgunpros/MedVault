package com.proje.medvault.user.repository;

import com.proje.medvault.user.entity.Patient;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Hasta veri erisim katmani.
public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findAllByOrderByCreatedAtDesc();
}
