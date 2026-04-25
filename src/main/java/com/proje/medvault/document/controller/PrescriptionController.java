package com.proje.medvault.document.controller;

import com.proje.medvault.document.dto.CreatePrescriptionRequest;
import com.proje.medvault.document.dto.PrescriptionResponse;
import com.proje.medvault.document.service.PrescriptionService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Recete olusturma, listeleme ve imza dogrulama endpoint'leri.
@RestController
@RequestMapping("/api/v1/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrescriptionResponse createPrescription(@Valid @RequestBody CreatePrescriptionRequest request) {
        return prescriptionService.createPrescription(request);
    }

    @GetMapping
    public List<PrescriptionResponse> getPrescriptions() {
        return prescriptionService.getAllPrescriptions();
    }

    @GetMapping("/{prescriptionId}/verify-signature")
    public boolean verifyPrescriptionSignature(@PathVariable Long prescriptionId) {
        return prescriptionService.verifyPrescriptionSignature(prescriptionId);
    }
}
