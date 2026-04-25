package com.proje.medvault.document.repository;

import com.proje.medvault.document.entity.HealthReport;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Saglik raporu veri erisim katmani.
public interface HealthReportRepository extends JpaRepository<HealthReport, Long> {

    List<HealthReport> findAllByOrderByCreatedAtDesc();
}
