package com.proje.medvault.document.service;

import com.proje.medvault.document.dto.CreatePrescriptionRequest;
import com.proje.medvault.document.dto.PrescriptionResponse;
import java.util.List;

// Recete olusturma ve listeleme sozlesmesi.
public interface PrescriptionService {

    PrescriptionResponse createPrescription(CreatePrescriptionRequest request);

    List<PrescriptionResponse> getAllPrescriptions();

    boolean verifyPrescriptionSignature(Long prescriptionId);
}
