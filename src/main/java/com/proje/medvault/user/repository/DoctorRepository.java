package com.proje.medvault.user.repository;

import com.proje.medvault.user.entity.Doctor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Doktor veri erisim katmani.
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findAllByOrderByCreatedAtDesc();
}
