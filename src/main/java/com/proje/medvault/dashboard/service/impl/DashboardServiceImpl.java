package com.proje.medvault.dashboard.service.impl;

import com.proje.medvault.dashboard.dto.DashboardOverviewResponse;
import com.proje.medvault.dashboard.service.DashboardService;
import com.proje.medvault.document.repository.HealthReportRepository;
import com.proje.medvault.document.repository.PrescriptionRepository;
import com.proje.medvault.user.repository.DoctorRepository;
import com.proje.medvault.user.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Veritabanindaki temel sayisal metrikleri toplar.
@Service
public class DashboardServiceImpl implements DashboardService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final HealthReportRepository healthReportRepository;
    private final PrescriptionRepository prescriptionRepository;

    public DashboardServiceImpl(
        PatientRepository patientRepository,
        DoctorRepository doctorRepository,
        HealthReportRepository healthReportRepository,
        PrescriptionRepository prescriptionRepository
    ) {
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.healthReportRepository = healthReportRepository;
        this.prescriptionRepository = prescriptionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardOverviewResponse getOverview() {
        return new DashboardOverviewResponse(
            patientRepository.count(),
            doctorRepository.count(),
            healthReportRepository.count(),
            prescriptionRepository.count()
        );
    }
}
