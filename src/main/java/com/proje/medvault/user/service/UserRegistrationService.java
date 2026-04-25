package com.proje.medvault.user.service;

import com.proje.medvault.user.dto.DoctorRegistrationRequest;
import com.proje.medvault.user.dto.PatientRegistrationRequest;
import com.proje.medvault.user.entity.Doctor;
import com.proje.medvault.user.entity.Patient;

// Kullanici kayit islemleri icin servis sozlesmesi.
public interface UserRegistrationService {

    Patient registerPatient(PatientRegistrationRequest request);

    Doctor registerDoctor(DoctorRegistrationRequest request);
}
