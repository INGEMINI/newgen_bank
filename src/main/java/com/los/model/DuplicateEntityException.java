package com.los.model;

// [Hinglish] Ye custom RuntimeException tab throw hoti hai jab database ya system me koi duplicate record/entity banane ki koshish ki jati hai.
public class DuplicateEntityException extends RuntimeException {
    // [Hinglish] Ye constructor error message ke saath DuplicateEntityException create karta hai.
    public DuplicateEntityException(String message) {
        super(message);
    }

    // [Hinglish] Ye constructor error message aur root cause (Throwable) dono ke saath DuplicateEntityException create karta hai.
    public DuplicateEntityException(String message, Throwable cause) {
        super(message, cause);
    }
}
