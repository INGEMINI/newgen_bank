package com.los.model;

// [Hinglish] Ye custom RuntimeException tab throw hoti hai jab requested entity (jaise customer ya application) system me nahi milti.
public class EntityNotFoundException extends RuntimeException {
    // [Hinglish] Ye constructor bataye gaye error message ke saath EntityNotFoundException initialize karta hai.
    public EntityNotFoundException(String message) {
        super(message);
    }
}
