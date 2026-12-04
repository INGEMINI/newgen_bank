package com.los.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 * DTO for Report 4 & Background Monitoring: Overdue Reviews.
 */
// [Hinglish] Ye DTO class Report 4 aur background monitoring ke liye un loan applications ki details store karti hai jinka review overdue ho chuka hai.
public class OverdueReviewItem {

    private Long applicationId;
    private String applicationNumber;
    private String customerId;
    private String customerName;
    private String customerMobile;
    private ProductType product;
    private BigDecimal requestedAmount;
    private OffsetDateTime submittedAt;
    private long daysWaiting;

    // [Hinglish] Ye default no-arg constructor ek khali OverdueReviewItem object create karta hai.
    public OverdueReviewItem() {
    }

    // [Hinglish] Neeche overdue application aur customer details (ID, number, customer info, product, amount, submittedAt, daysWaiting) ke getters aur setters hain.
    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }

    public String getApplicationNumber() { return applicationNumber; }
    public void setApplicationNumber(String applicationNumber) { this.applicationNumber = applicationNumber; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerMobile() { return customerMobile; }
    public void setCustomerMobile(String customerMobile) { this.customerMobile = customerMobile; }

    public ProductType getProduct() { return product; }
    public void setProduct(ProductType product) { this.product = product; }

    public BigDecimal getRequestedAmount() { return requestedAmount; }
    public void setRequestedAmount(BigDecimal requestedAmount) { this.requestedAmount = requestedAmount; }

    public OffsetDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(OffsetDateTime submittedAt) { this.submittedAt = submittedAt; }

    public long getDaysWaiting() { return daysWaiting; }
    public void setDaysWaiting(long daysWaiting) { this.daysWaiting = daysWaiting; }
}
