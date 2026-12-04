package com.los.model;

import java.util.EnumSet;
import java.util.Set;

/**
 * Enterprise Role-Based Access Control (RBAC) System for Mini LOS.
 */
// [Hinglish] Ye enum Mini LOS ke Role-Based Access Control (RBAC) system ke sabhi user roles aur unki allowed permissions ko define karta hai.
public enum UserRole {

    LOAN_OFFICER(EnumSet.of(
            Permission.CUSTOMER_CREATE,
            Permission.CUSTOMER_READ,
            Permission.APPLICATION_READ,
            Permission.APPLICATION_DRAFT_CREATE,
            Permission.APPLICATION_DRAFT_EDIT,
            Permission.APPLICATION_SUBMIT,
            Permission.REPORTS_VIEW
    )),

    CREDIT_OFFICER(EnumSet.of(
            Permission.CUSTOMER_READ,
            Permission.APPLICATION_READ,
            Permission.APPLICATION_REVIEW,
            Permission.REPORTS_VIEW,
            Permission.AUDIT_LOG_VIEW
    )),

    DISBURSEMENT_OFFICER(EnumSet.of(
            Permission.CUSTOMER_READ,
            Permission.APPLICATION_READ,
            Permission.APPLICATION_DISBURSE,
            Permission.REPORTS_VIEW,
            Permission.AUDIT_LOG_VIEW
    )),

    AUDITOR(EnumSet.of(
            Permission.CUSTOMER_READ,
            Permission.APPLICATION_READ,
            Permission.REPORTS_VIEW,
            Permission.AUDIT_LOG_VIEW
    )),

    ADMIN(EnumSet.allOf(Permission.class));

    private final Set<Permission> permissions;

    // [Hinglish] Enum constructor jo har role ke liye uske allowed permissions ka set assign karta hai.
    UserRole(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    // [Hinglish] Ye method check karta hai ki is role ke paas di gayi Permission hai ya nahi, aur boolean return karta hai.
    public boolean hasPermission(Permission permission) {
        return permissions.contains(permission);
    }

    // [Hinglish] Is role ko assigned sabhi permissions ka ek defensive copy Set return karta hai.
    public Set<Permission> getPermissions() {
        return EnumSet.copyOf(permissions);
    }

    // [Hinglish] Ye static method input string (val) ko case-insensitive match karke UserRole return karta hai; null/blank par LOAN_OFFICER fallback deta hai aur unknown role par IllegalArgumentException throw karta hai.
    public static UserRole fromString(String val) {
        if (val == null || val.trim().isEmpty()) {
            return LOAN_OFFICER; // Default safe fallback
        }
        for (UserRole role : values()) {
            if (role.name().equalsIgnoreCase(val.trim())) {
                return role;
            }
        }
        throw new IllegalArgumentException("Unknown User Role: " + val);
    }
}
