package com.los.model;

// [Hinglish] Ye custom RuntimeException tab throw hoti hai jab LoanApplication ko ek status se doosre invalid status me transition karne ki koshish ki jati hai.
public class InvalidStateTransitionException extends RuntimeException {

    private final ApplicationStatus fromStatus;
    private final ApplicationStatus toStatus;

    // [Hinglish] Ye constructor fromStatus aur toStatus ke saath formatted error message banakar InvalidStateTransitionException create karta hai.
    public InvalidStateTransitionException(ApplicationStatus fromStatus, ApplicationStatus toStatus) {
        super(String.format("Invalid state transition from [%s] to [%s]", fromStatus, toStatus));
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
    }

    // [Hinglish] Ye constructor sirf custom error message ke saath exception banata hai (fromStatus aur toStatus ko null rakhta hai).
    public InvalidStateTransitionException(String message) {
        super(message);
        this.fromStatus = null;
        this.toStatus = null;
    }

    // [Hinglish] Ye getter woh original ApplicationStatus return karta hai jahan se transition shuru hua tha.
    public ApplicationStatus getFromStatus() {
        return fromStatus;
    }

    // [Hinglish] Ye getter woh target ApplicationStatus return karta hai jis par invalid transition attempt hua tha.
    public ApplicationStatus getToStatus() {
        return toStatus;
    }
}
