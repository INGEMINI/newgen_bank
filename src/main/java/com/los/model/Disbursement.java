package com.los.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * Disbursement record.
 */
// [Hinglish] Ye class loan disbursement record ko represent karti hai, jisme disbursement ID, application ID, reference, amount aur timestamp store hota hai.
public class Disbursement {

    private Long disbursementId;
    private Long applicationId;
    private String reference;
    private BigDecimal amount;
    private OffsetDateTime disbursedAt;

    // [Hinglish] Ye default no-arg constructor ek khali Disbursement object banata hai.
    public Disbursement() {
    }

    // [Hinglish] Ye constructor applicationId, reference, amount aur disbursedAt ke saath naya Disbursement object banata hai (bina disbursementId ke).
    public Disbursement(Long applicationId, String reference, BigDecimal amount, OffsetDateTime disbursedAt) {
        this.applicationId = applicationId;
        this.reference = reference;
        this.amount = amount;
        this.disbursedAt = disbursedAt;
    }

    // [Hinglish] Ye full constructor disbursementId samet sabhi fields ko initialize karke Disbursement object banata hai.
    public Disbursement(Long disbursementId, Long applicationId, String reference, BigDecimal amount, OffsetDateTime disbursedAt) {
        this.disbursementId = disbursementId;
        this.applicationId = applicationId;
        this.reference = reference;
        this.amount = amount;
        this.disbursedAt = disbursedAt;
    }

    // [Hinglish] Neeche saari fields (disbursementId, applicationId, reference, amount, disbursedAt) ke standard getters aur setters hain.
    public Long getDisbursementId() {
        return disbursementId;
    }

    public void setDisbursementId(Long disbursementId) {
        this.disbursementId = disbursementId;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public OffsetDateTime getDisbursedAt() {
        return disbursedAt;
    }

    public void setDisbursedAt(OffsetDateTime disbursedAt) {
        this.disbursedAt = disbursedAt;
    }

    // [Hinglish] Ye method Disbursement object ki details ko readable String format me return karta hai.
    @Override
    public String toString() {
        return "Disbursement{" +
                "disbursementId=" + disbursementId +
                ", applicationId=" + applicationId +
                ", reference='" + reference + '\'' +
                ", amount=" + amount +
                ", disbursedAt=" + disbursedAt +
                '}';
    }
}
