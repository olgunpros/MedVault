package com.proje.medvault.user.controller;

import com.proje.medvault.user.dto.DoctorRegistrationRequest;
import com.proje.medvault.user.dto.PatientRegistrationRequest;
import com.proje.medvault.user.dto.RegistrationResponse;
import com.proje.medvault.user.entity.User;
import com.proje.medvault.user.service.UserRegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Basit kayit endpoint'leri.
@RestController
@RequestMapping("/api/v1/registrations")
public class RegistrationController {

    private final UserRegistrationService userRegistrationService;

    public RegistrationController(UserRegistrationService userRegistrationService) {
        this.userRegistrationService = userRegistrationService;
    }

    @PostMapping("/patients")
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationResponse registerPatient(@Valid @RequestBody PatientRegistrationRequest request) {
        return toResponse(userRegistrationService.registerPatient(request));
    }

    @PostMapping("/doctors")
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationResponse registerDoctor(@Valid @RequestBody DoctorRegistrationRequest request) {
        return toResponse(userRegistrationService.registerDoctor(request));
    }

    private RegistrationResponse toResponse(User user) {
        return new RegistrationResponse(user.getId(), user.getRole().name(), user.getEmail());
    }
}
