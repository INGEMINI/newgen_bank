package com.los.model;

// [Hinglish] Ye enum loan application lifecycle ke dauran hone wale sabhi audit actions (jaise create, submit, approve, disburse) ko define karta hai.
public enum ActionType {
    CREATE,
    UPDATE,
    SUBMIT,
    REVIEW_APPROVE,
    REVIEW_REJECT,
    DISBURSE,
    CORE_BANKING_SYNC,
    ALERT_RAISED
}
