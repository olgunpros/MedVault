package com.proje.medvault.user.service.impl;

import com.proje.medvault.user.dto.UserSummaryResponse;
import com.proje.medvault.user.repository.DoctorRepository;
import com.proje.medvault.user.repository.PatientRepository;
import com.proje.medvault.user.service.UserQueryService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Entity verilerini frontend dostu ozet DTO'lara cevirir.
@Service
public class UserQueryServiceImpl implements UserQueryService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public UserQueryServiceImpl(PatientRepository patientRepository, DoctorRepository doctorRepository) {
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserSummaryResponse> getPatients() {
        return patientRepository.findAllByOrderByCreatedAtDesc()
            .stream()
            .map(patient -> new UserSummaryResponse(
                patient.getId(),
                patient.getFirstName() + " " + patient.getLastName(),
                patient.getEmail(),
                patient.getRole().name(),
                patient.getInsurancePolicyNumber()
            ))
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserSummaryResponse> getDoctors() {
        return doctorRepository.findAllByOrderByCreatedAtDesc()
            .stream()
            .map(doctor -> new UserSummaryResponse(
                doctor.getId(),
                doctor.getFirstName() + " " + doctor.getLastName(),
                doctor.getEmail(),
                doctor.getRole().name(),
                doctor.getLicenseNumber()
            ))
            .toList();
    }
}
