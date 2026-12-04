package com.los.model;

import java.math.BigDecimal;

/**
 * DTO for Report 3: Disbursement Summary (Daily, Monthly, Quarterly, and Branch views).
 */
// [Hinglish] Ye DTO class Report 3 (Disbursement Summary) ke data ko hold karti hai — daily, monthly, quarterly ya branch-wise total disbursements aur amount dikhane ke liye.
public class DisbursementSummaryItem {

    private String periodOrBranch;
    private String secondaryInfo;
    private long totalDisbursements;
    private BigDecimal totalDisbursedAmount;

    // [Hinglish] Ye default no-arg constructor ek khali DisbursementSummaryItem object create karta hai.
    public DisbursementSummaryItem() {
    }

    // [Hinglish] Ye constructor period/branch, total disbursements count aur total disbursed amount ke saath summary item initialize karta hai.
    public DisbursementSummaryItem(String periodOrBranch, long totalDisbursements, BigDecimal totalDisbursedAmount) {
        this.periodOrBranch = periodOrBranch;
        this.totalDisbursements = totalDisbursements;
        this.totalDisbursedAmount = totalDisbursedAmount;
    }

    // [Hinglish] Ye constructor secondaryInfo (extra details) ke saath poora DisbursementSummaryItem object initialize karta hai.
    public DisbursementSummaryItem(String periodOrBranch, String secondaryInfo, long totalDisbursements, BigDecimal totalDisbursedAmount) {
        this.periodOrBranch = periodOrBranch;
        this.secondaryInfo = secondaryInfo;
        this.totalDisbursements = totalDisbursements;
        this.totalDisbursedAmount = totalDisbursedAmount;
    }

    // [Hinglish] Neeche saari summary fields (periodOrBranch, secondaryInfo, totalDisbursements, totalDisbursedAmount) ke getters aur setters hain.
    public String getPeriodOrBranch() { return periodOrBranch; }
    public void setPeriodOrBranch(String periodOrBranch) { this.periodOrBranch = periodOrBranch; }

    public String getSecondaryInfo() { return secondaryInfo; }
    public void setSecondaryInfo(String secondaryInfo) { this.secondaryInfo = secondaryInfo; }

    public long getTotalDisbursements() { return totalDisbursements; }
    public void setTotalDisbursements(long totalDisbursements) { this.totalDisbursements = totalDisbursements; }

    public BigDecimal getTotalDisbursedAmount() { return totalDisbursedAmount; }
    public void setTotalDisbursedAmount(BigDecimal totalDisbursedAmount) { this.totalDisbursedAmount = totalDisbursedAmount; }
}
