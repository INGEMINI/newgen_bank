package com.los.model;

import java.time.OffsetDateTime;

/**
 * Audit log record for background utility executions.
 */
// [Hinglish] Ye model class background utility executions ke audit log record (timestamps, result, processed counts aur error details) ko store karti hai.
public class UtilityRun {

    private Long runId;
    private String utilityName;
    private OffsetDateTime startedAt;
    private OffsetDateTime completedAt;
    private UtilityResult result;
    private int applicationsProcessed;
    private int alertsCreated;
    private String errorMessage;

    // [Hinglish] Default no-argument constructor jo ek empty UtilityRun object create karta hai.
    public UtilityRun() {
    }

    // [Hinglish] Parameterized constructor jo utilityName aur startedAt timestamp ke saath UtilityRun object initialize karta hai.
    public UtilityRun(String utilityName, OffsetDateTime startedAt) {
        this.utilityName = utilityName;
        this.startedAt = startedAt;
    }

    // [Hinglish] Neeche saare fields ke liye standard POJO getter aur setter methods diye gaye hain.
    // [Hinglish] runId return karta hai.
    public Long getRunId() {
        return runId;
    }

    // [Hinglish] runId set karta hai.
    public void setRunId(Long runId) {
        this.runId = runId;
    }

    // [Hinglish] utilityName return karta hai.
    public String getUtilityName() {
        return utilityName;
    }

    // [Hinglish] utilityName set karta hai.
    public void setUtilityName(String utilityName) {
        this.utilityName = utilityName;
    }

    // [Hinglish] Execution start timestamp (startedAt) return karta hai.
    public OffsetDateTime getStartedAt() {
        return startedAt;
    }

    // [Hinglish] Execution start timestamp (startedAt) set karta hai.
    public void setStartedAt(OffsetDateTime startedAt) {
        this.startedAt = startedAt;
    }

    // [Hinglish] Execution completion timestamp (completedAt) return karta hai.
    public OffsetDateTime getCompletedAt() {
        return completedAt;
    }

    // [Hinglish] Execution completion timestamp (completedAt) set karta hai.
    public void setCompletedAt(OffsetDateTime completedAt) {
        this.completedAt = completedAt;
    }

    // [Hinglish] UtilityRun ka execution result (UtilityResult) return karta hai.
    public UtilityResult getResult() {
        return result;
    }

    // [Hinglish] UtilityRun ka execution result (UtilityResult) set karta hai.
    public void setResult(UtilityResult result) {
        this.result = result;
    }

    // [Hinglish] Process ki gayi applications ka total count return karta hai.
    public int getApplicationsProcessed() {
        return applicationsProcessed;
    }

    // [Hinglish] Process ki gayi applications ka total count set karta hai.
    public void setApplicationsProcessed(int applicationsProcessed) {
        this.applicationsProcessed = applicationsProcessed;
    }

    // [Hinglish] Create kiye gaye system alerts ka count return karta hai.
    public int getAlertsCreated() {
        return alertsCreated;
    }

    // [Hinglish] Create kiye gaye system alerts ka count set karta hai.
    public void setAlertsCreated(int alertsCreated) {
        this.alertsCreated = alertsCreated;
    }

    // [Hinglish] Agar koi error aayi ho to uska errorMessage return karta hai.
    public String getErrorMessage() {
        return errorMessage;
    }

    // [Hinglish] Error message set karta hai.
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    // [Hinglish] UtilityRun object ke sabhi fields ka readable String representation return karta hai.
    @Override
    public String toString() {
        return "UtilityRun{" +
                "runId=" + runId +
                ", utilityName='" + utilityName + '\'' +
                ", startedAt=" + startedAt +
                ", completedAt=" + completedAt +
                ", result=" + result +
                ", applicationsProcessed=" + applicationsProcessed +
                ", alertsCreated=" + alertsCreated +
                ", errorMessage='" + errorMessage + '\'' +
                '}';
    }
}
