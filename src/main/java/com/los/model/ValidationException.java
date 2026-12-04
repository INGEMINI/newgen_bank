package com.los.model;

import java.util.Collections;
import java.util.List;

// [Hinglish] Ye custom RuntimeException class validation failures ke dauran ek ya multiple error messages ko hold karne ke liye use hoti hai.
public class ValidationException extends RuntimeException {

    private final List<String> errors;

    // [Hinglish] Ye constructor single validation error message ko exception message aur single-element errors list ke roop mein store karta hai.
    public ValidationException(String message) {
        super(message);
        this.errors = Collections.singletonList(message);
    }

    // [Hinglish] Ye constructor multiple validation errors ki list leta hai, unhe "; " se join karke exception message banata hai aur errors list store karta hai.
    public ValidationException(List<String> errors) {
        super(String.join("; ", errors));
        this.errors = errors;
    }

    // [Hinglish] Validation failures ke sabhi error messages ki list return karta hai.
    public List<String> getErrors() {
        return errors;
    }
}
