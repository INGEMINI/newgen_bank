package com.los.model;

import java.math.BigDecimal;

/**
 * DTO for Report 2: Product & Branch Pipeline.
 */
// [Hinglish] Ye DTO class Product aur Branch Pipeline report (Report 2) ke grouped summary data ko store karne ke liye use hoti hai.
public class PipelineSummaryItem {

    private String groupKey1; // e.g. Product or Branch Code
    private String groupKey2; // e.g. Status or Branch Name
    private String groupKey3; // e.g. Product
    private long totalApplications;
    private BigDecimal totalRequestedAmount;

    // [Hinglish] Default no-argument constructor jo ek empty PipelineSummaryItem object initialize karta hai.
    public PipelineSummaryItem() {
    }

    // [Hinglish] Parameterized constructor jo groupKey1, groupKey2, totalApplications aur totalRequestedAmount set karke object banata hai.
    public PipelineSummaryItem(String groupKey1, String groupKey2, long totalApplications, BigDecimal totalRequestedAmount) {
        this.groupKey1 = groupKey1;
        this.groupKey2 = groupKey2;
        this.totalApplications = totalApplications;
        this.totalRequestedAmount = totalRequestedAmount;
    }

    // [Hinglish] Parameterized constructor jo teeno group keys (groupKey1, groupKey2, groupKey3) ke saath totalApplications aur totalRequestedAmount initialize karta hai.
    public PipelineSummaryItem(String groupKey1, String groupKey2, String groupKey3, long totalApplications, BigDecimal totalRequestedAmount) {
        this.groupKey1 = groupKey1;
        this.groupKey2 = groupKey2;
        this.groupKey3 = groupKey3;
        this.totalApplications = totalApplications;
        this.totalRequestedAmount = totalRequestedAmount;
    }

    // [Hinglish] Neeche saare fields ke liye standard POJO getter aur setter methods diye gaye hain.
    // [Hinglish] groupKey1 ki value get aur set karne ke methods.
    public String getGroupKey1() { return groupKey1; }
    public void setGroupKey1(String groupKey1) { this.groupKey1 = groupKey1; }

    // [Hinglish] groupKey2 ki value get aur set karne ke methods.
    public String getGroupKey2() { return groupKey2; }
    public void setGroupKey2(String groupKey2) { this.groupKey2 = groupKey2; }

    // [Hinglish] groupKey3 ki value get aur set karne ke methods.
    public String getGroupKey3() { return groupKey3; }
    public void setGroupKey3(String groupKey3) { this.groupKey3 = groupKey3; }

    // [Hinglish] totalApplications count get aur set karne ke methods.
    public long getTotalApplications() { return totalApplications; }
    public void setTotalApplications(long totalApplications) { this.totalApplications = totalApplications; }

    // [Hinglish] totalRequestedAmount get aur set karne ke methods.
    public BigDecimal getTotalRequestedAmount() { return totalRequestedAmount; }
    public void setTotalRequestedAmount(BigDecimal totalRequestedAmount) { this.totalRequestedAmount = totalRequestedAmount; }
}
