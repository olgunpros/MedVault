package com.proje.medvault.user.service.impl;

import com.proje.medvault.crypto.service.PasswordService;
import com.proje.medvault.user.dto.DoctorRegistrationRequest;
import com.proje.medvault.user.dto.PatientRegistrationRequest;
import com.proje.medvault.user.entity.Doctor;
import com.proje.medvault.user.entity.Patient;
import com.proje.medvault.user.entity.UserRole;
import com.proje.medvault.user.repository.DoctorRepository;
import com.proje.medvault.user.repository.PatientRepository;
import com.proje.medvault.user.service.UserRegistrationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// DTO verilerini entity'lere cevirip salted parola hash'i ile kaydeder.
@Service
public class UserRegistrationServiceImpl implements UserRegistrationService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final PasswordService passwordService;

    public UserRegistrationServiceImpl(
        PatientRepository patientRepository,
        DoctorRepository doctorRepository,
        PasswordService passwordService
    ) {
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.passwordService = passwordService;
    }

    @Override
    @Transactional
    public Patient registerPatient(PatientRegistrationRequest request) {
        Patient patient = new Patient();
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setNationalId(request.getNationalId());
        patient.setEmail(request.getEmail());
        patient.setPhoneNumber(request.getPhoneNumber());
        patient.setIban(request.getIban());
        patient.setInsurancePolicyNumber(request.getInsurancePolicyNumber());
        patient.setEmergencyContactCard(request.getEmergencyContactCard());
        patient.setPasswordHash(passwordService.hashPassword(request.getPassword()));
        patient.setRole(UserRole.PATIENT);
        return patientRepository.save(patient);
    }

    @Override
    @Transactional
    public Doctor registerDoctor(DoctorRegistrationRequest request) {
        Doctor doctor = new Doctor();
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setNationalId(request.getNationalId());
        doctor.setEmail(request.getEmail());
        doctor.setPhoneNumber(request.getPhoneNumber());
        doctor.setLicenseNumber(request.getLicenseNumber());
        doctor.setSpecialty(request.getSpecialty());
        doctor.setPublicKeyPem(request.getPublicKeyPem());
        doctor.setPasswordHash(passwordService.hashPassword(request.getPassword()));
        doctor.setRole(UserRole.DOCTOR);
        return doctorRepository.save(doctor);
    }
}
