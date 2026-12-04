package com.los.model;

import java.math.BigDecimal;

/**
 * DTO for Report 6: Repeat Applicants.
 */
// [Hinglish] Ye DTO class Repeat Applicants report (Report 6) ke liye customer ki details, application count aur total requested amount store karti hai.
public class RepeatApplicantItem {

    private String customerId;
    private String customerName;
    private String mobile;
    private long applicationCount;
    private BigDecimal totalRequestedAmount;

    // [Hinglish] Default no-argument constructor jo ek empty RepeatApplicantItem object banata hai.
    public RepeatApplicantItem() {
    }

    // [Hinglish] Neeche saare fields ke liye standard POJO getter aur setter methods diye gaye hain.
    // [Hinglish] customerId get aur set karne ke methods.
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    // [Hinglish] customerName get aur set karne ke methods.
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    // [Hinglish] mobile number get aur set karne ke methods.
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    // [Hinglish] applicationCount get aur set karne ke methods.
    public long getApplicationCount() { return applicationCount; }
    public void setApplicationCount(long applicationCount) { this.applicationCount = applicationCount; }

    // [Hinglish] totalRequestedAmount get aur set karne ke methods.
    public BigDecimal getTotalRequestedAmount() { return totalRequestedAmount; }
    public void setTotalRequestedAmount(BigDecimal totalRequestedAmount) { this.totalRequestedAmount = totalRequestedAmount; }
}
