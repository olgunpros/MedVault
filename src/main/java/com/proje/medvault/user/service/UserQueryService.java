package com.proje.medvault.user.service;

import com.proje.medvault.user.dto.UserSummaryResponse;
import java.util.List;

// Frontend liste ekranlari icin kullanici sorgulama sozlesmesi.
public interface UserQueryService {

    List<UserSummaryResponse> getPatients();

    List<UserSummaryResponse> getDoctors();
}
