package com.proje.medvault.dashboard.dto;

// Anasayfadaki metrik kutulari icin ozet veri.
public class DashboardOverviewResponse {

    private final long patientCount;
    private final long doctorCount;
    private final long reportCount;
    private final long prescriptionCount;

    public DashboardOverviewResponse(long patientCount, long doctorCount, long reportCount, long prescriptionCount) {
        this.patientCount = patientCount;
        this.doctorCount = doctorCount;
        this.reportCount = reportCount;
        this.prescriptionCount = prescriptionCount;
    }

    public long getPatientCount() {
        return patientCount;
    }

    public long getDoctorCount() {
        return doctorCount;
    }

    public long getReportCount() {
        return reportCount;
    }

    public long getPrescriptionCount() {
        return prescriptionCount;
    }
}
