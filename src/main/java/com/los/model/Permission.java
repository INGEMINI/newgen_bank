package com.los.model;

/**
 * Granular business permissions for Role-Based Access Control.
 */
// [Hinglish] Ye enum Role-Based Access Control (RBAC) ke liye saari granular business permissions define karta hai (jaise customer create/read, application review/disburse, reports, aur admin settings).
public enum Permission {
    CUSTOMER_CREATE,
    CUSTOMER_READ,
    APPLICATION_READ,
    APPLICATION_DRAFT_CREATE,
    APPLICATION_DRAFT_EDIT,
    APPLICATION_SUBMIT,
    APPLICATION_REVIEW,
    APPLICATION_DISBURSE,
    REPORTS_VIEW,
    UTILITIES_EXECUTE,
    AUDIT_LOG_VIEW,
    ADMIN_SETTINGS
}
