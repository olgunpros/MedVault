package com.proje.medvault.document.service.impl;

import com.proje.medvault.common.exception.ResourceNotFoundException;
import com.proje.medvault.crypto.service.CryptoService;
import com.proje.medvault.document.dto.CreatePrescriptionRequest;
import com.proje.medvault.document.dto.PrescriptionResponse;
import com.proje.medvault.document.entity.Prescription;
import com.proje.medvault.document.repository.PrescriptionRepository;
import com.proje.medvault.document.service.PrescriptionService;
import com.proje.medvault.user.entity.Doctor;
import com.proje.medvault.user.entity.Patient;
import com.proje.medvault.user.repository.DoctorRepository;
import com.proje.medvault.user.repository.PatientRepository;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Recete icerigini de rapor gibi sifreleyip imzalar.
@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final CryptoService cryptoService;

    public PrescriptionServiceImpl(
        PrescriptionRepository prescriptionRepository,
        PatientRepository patientRepository,
        DoctorRepository doctorRepository,
        CryptoService cryptoService
    ) {
        this.prescriptionRepository = prescriptionRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.cryptoService = cryptoService;
    }

    @Override
    @Transactional
    public PrescriptionResponse createPrescription(CreatePrescriptionRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
            .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadi"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
            .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadi"));

        // Recete icerigi private key ile imzalanir.
        PrivateKey privateKey = cryptoService.parsePrivateKey(request.getDoctorPrivateKeyPem());
        String digest = cryptoService.sha256Hex(request.getMedicationDetails());
        String signature = cryptoService.signContent(request.getMedicationDetails(), privateKey);

        Prescription prescription = new Prescription();
        prescription.setPatient(patient);
        prescription.setDoctor(doctor);
        prescription.setTitle(request.getTitle());
        prescription.setMedicationDetails(request.getMedicationDetails());
        prescription.setSha256DigestHex(digest);
        prescription.setSignatureBase64(signature);

        Prescription savedPrescription = prescriptionRepository.save(prescription);
        return toResponse(savedPrescription);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getAllPrescriptions() {
        return prescriptionRepository.findAllByOrderByCreatedAtDesc()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean verifyPrescriptionSignature(Long prescriptionId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
            .orElseThrow(() -> new ResourceNotFoundException("Recete bulunamadi"));

        // Converter sayesinde burada cozulmus plaintext recete okunur.
        String details = prescription.getMedicationDetails();
        String recalculatedDigest = cryptoService.sha256Hex(details);
        if (!recalculatedDigest.equals(prescription.getSha256DigestHex())) {
            return false;
        }

        PublicKey publicKey = cryptoService.parsePublicKey(prescription.getDoctor().getPublicKeyPem());
        return cryptoService.verifySignature(details, prescription.getSignatureBase64(), publicKey);
    }

    private PrescriptionResponse toResponse(Prescription prescription) {
        return new PrescriptionResponse(
            prescription.getId(),
            prescription.getTitle(),
            prescription.getDoctor().getFirstName() + " " + prescription.getDoctor().getLastName(),
            prescription.getPatient().getFirstName() + " " + prescription.getPatient().getLastName(),
            prescription.getMedicationDetails(),
            prescription.getSha256DigestHex(),
            prescription.getCreatedAt().toString()
        );
    }
}
