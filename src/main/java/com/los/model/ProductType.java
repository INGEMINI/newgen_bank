package com.los.model;

/**
 * Supported Loan Product Types.
 */
// [Hinglish] Ye enum system mein supported loan product types (PERSONAL aur EDUCATION) ko define karta hai.
public enum ProductType {
    PERSONAL,
    EDUCATION;

    // [Hinglish] Ye static method input string (val) ko trim aur case-insensitive match karke matching ProductType enum return karta hai; null input par null aur invalid value par IllegalArgumentException throw karta hai.
    public static ProductType fromString(String val) {
        if (val == null) return null;
        for (ProductType pt : values()) {
            if (pt.name().equalsIgnoreCase(val.trim())) {
                return pt;
            }
        }
        throw new IllegalArgumentException("Unknown product type: " + val);
    }
}
