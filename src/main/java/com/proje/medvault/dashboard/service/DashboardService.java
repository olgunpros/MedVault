package com.proje.medvault.dashboard.service;

import com.proje.medvault.dashboard.dto.DashboardOverviewResponse;

// Dashboard ozet metriklerini ureten servis.
public interface DashboardService {

    DashboardOverviewResponse getOverview();
}
