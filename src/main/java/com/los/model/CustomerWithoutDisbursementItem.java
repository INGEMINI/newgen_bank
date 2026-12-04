package com.los.model;

import java.time.OffsetDateTime;

/**
 * DTO for Report 5: Customers Without Disbursement.
 */
// [Hinglish] Ye DTO class Report 5 ke un customers ka data hold karti hai jinka abhi tak koi loan disburse nahi hua hai.
public class CustomerWithoutDisbursementItem {

    private String customerId;
    private String customerName;
    private String mobile;
    private OffsetDateTime registrationDate;
    private long totalApplications;

    // [Hinglish] Ye default constructor ek khali CustomerWithoutDisbursementItem DTO create karta hai.
    public CustomerWithoutDisbursementItem() {
    }

    // [Hinglish] Niche diye gaye getters aur setters customer aur uski total applications ki report details ko read aur update karte hain.
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public OffsetDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(OffsetDateTime registrationDate) { this.registrationDate = registrationDate; }

    public long getTotalApplications() { return totalApplications; }
    public void setTotalApplications(long totalApplications) { this.totalApplications = totalApplications; }
}
