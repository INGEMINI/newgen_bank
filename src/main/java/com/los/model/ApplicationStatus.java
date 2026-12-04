package com.los.model;

import java.util.EnumSet;
import java.util.Set;

/**
 * Strict Finite State Machine for Loan Application Lifecycle.
 *
 * Transitions:
 *  DRAFT -> UNDER_REVIEW (if eligible)
 *  DRAFT -> REJECTED (if ineligible)
 *  UNDER_REVIEW -> CREDIT_APPROVAL (if approved)
 *  UNDER_REVIEW -> REJECTED (if rejected)
 *  CREDIT_APPROVAL -> DISBURSED
 *  DISBURSED -> CORE_BANKING_PUSH
 *  DISBURSED -> EXIT (direct exit upon core push completion)
 *  CORE_BANKING_PUSH -> EXIT
 *
 * Terminal States: REJECTED, EXIT
 */
// [Hinglish] Ye enum loan application ke sabhi lifecycle states aur unke strict state-machine transition rules ko manage karta hai.
public enum ApplicationStatus {
    DRAFT,
    UNDER_REVIEW,
    CREDIT_APPROVAL,
    REJECTED,
    DISBURSED,
    CORE_BANKING_PUSH,
    EXIT;

    // [Hinglish] Ye method check karta hai ki current status terminal (REJECTED ya EXIT) hai ya nahi, aur boolean return karta hai.
    public boolean isTerminal() {
        return this == REJECTED || this == EXIT;
    }

    // [Hinglish] Ye method check karta hai ki current status se diye gaye nextStatus par transition allowed hai ya nahi, aur true/false return karta hai.
    public boolean canTransitionTo(ApplicationStatus nextStatus) {
        if (this == nextStatus) {
            return false;
        }
        return switch (this) {
            case DRAFT -> nextStatus == UNDER_REVIEW || nextStatus == REJECTED;
            case UNDER_REVIEW -> nextStatus == CREDIT_APPROVAL || nextStatus == REJECTED;
            case CREDIT_APPROVAL -> nextStatus == DISBURSED;
            case DISBURSED -> nextStatus == CORE_BANKING_PUSH || nextStatus == EXIT;
            case CORE_BANKING_PUSH -> nextStatus == EXIT;
            case REJECTED, EXIT -> false; // Strictly terminal
        };
    }

    // [Hinglish] Ye static method string value ko trim aur case-insensitive match karke corresponding ApplicationStatus enum return karta hai, aur unknown value par IllegalArgumentException throw karta hai.
    public static ApplicationStatus fromString(String val) {
        if (val == null) return null;
        for (ApplicationStatus status : values()) {
            if (status.name().equalsIgnoreCase(val.trim())) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown application status: " + val);
    }
}
