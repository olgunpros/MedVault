package com.proje.medvault.user.controller;

import com.proje.medvault.user.dto.UserSummaryResponse;
import com.proje.medvault.user.service.UserQueryService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Frontend secim kutulari icin doktor ve hasta listelerini sunar.
@RestController
@RequestMapping("/api/v1/users")
public class UserDirectoryController {

    private final UserQueryService userQueryService;

    public UserDirectoryController(UserQueryService userQueryService) {
        this.userQueryService = userQueryService;
    }

    @GetMapping("/patients")
    public List<UserSummaryResponse> getPatients() {
        return userQueryService.getPatients();
    }

    @GetMapping("/doctors")
    public List<UserSummaryResponse> getDoctors() {
        return userQueryService.getDoctors();
    }
}
