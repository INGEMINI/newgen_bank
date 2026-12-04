package com.los.model;

import java.time.OffsetDateTime;

/**
 * System Alert record for monitoring and SLA tracking.
 */
// [Hinglish] Ye model class system monitoring aur SLA tracking ke liye generate hone wale alert records ko represent karti hai.
public class SystemAlert {

    private Long alertId;
    private Long applicationId;
    private String alertType;
    private OffsetDateTime createdAt;

    // [Hinglish] Default no-argument constructor jo ek empty SystemAlert object create karta hai.
    public SystemAlert() {
    }

    // [Hinglish] Parameterized constructor jo applicationId aur alertType set karta hai aur createdAt ko current timestamp par initialize karta hai.
    public SystemAlert(Long applicationId, String alertType) {
        this.applicationId = applicationId;
        this.alertType = alertType;
        this.createdAt = OffsetDateTime.now();
    }

    // [Hinglish] Full parameterized constructor jo database se load karte waqt alertId, applicationId, alertType aur createdAt set karta hai.
    public SystemAlert(Long alertId, Long applicationId, String alertType, OffsetDateTime createdAt) {
        this.alertId = alertId;
        this.applicationId = applicationId;
        this.alertType = alertType;
        this.createdAt = createdAt;
    }

    // [Hinglish] Neeche saare fields ke liye standard POJO getter aur setter methods diye gaye hain.
    // [Hinglish] alertId return karta hai.
    public Long getAlertId() {
        return alertId;
    }

    // [Hinglish] alertId set karta hai.
    public void setAlertId(Long alertId) {
        this.alertId = alertId;
    }

    // [Hinglish] applicationId return karta hai.
    public Long getApplicationId() {
        return applicationId;
    }

    // [Hinglish] applicationId set karta hai.
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    // [Hinglish] alertType return karta hai.
    public String getAlertType() {
        return alertType;
    }

    // [Hinglish] alertType set karta hai.
    public void setAlertType(String alertType) {
        this.alertType = alertType;
    }

    // [Hinglish] Alert creation timestamp (createdAt) return karta hai.
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    // [Hinglish] Alert creation timestamp (createdAt) set karta hai.
    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // [Hinglish] SystemAlert object ke sabhi fields ka readable String representation return karta hai.
    @Override
    public String toString() {
        return "SystemAlert{" +
                "alertId=" + alertId +
                ", applicationId=" + applicationId +
                ", alertType='" + alertType + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
