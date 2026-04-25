package com.proje.medvault.document.repository;

import com.proje.medvault.document.entity.Prescription;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Recete veri erisim katmani.
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findAllByOrderByCreatedAtDesc();
}
