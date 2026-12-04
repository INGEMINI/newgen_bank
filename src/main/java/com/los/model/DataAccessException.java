package com.los.model;

// [Hinglish] Ye runtime exception database ya data access layer mein aane wale errors ko wrap karne ke liye use hota hai.
public class DataAccessException extends RuntimeException {
    // [Hinglish] Ye constructor error message ke saath DataAccessException create karta hai.
    public DataAccessException(String message) {
        super(message);
    }

    // [Hinglish] Ye constructor error message aur original cause exception ke saath DataAccessException create karta hai.
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
