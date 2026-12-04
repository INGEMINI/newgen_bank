package com.los.model;

import java.time.OffsetDateTime;

/**
 * Enterprise Application User model with assigned UserRole.
 */
// [Hinglish] Ye model class system ke application user ki details (username, fullName, role, email, branchCode) store karne ke liye use hoti hai.
public class AppUser {

    private Long userId;
    private String username;
    private String fullName;
    private UserRole role;
    private String email;
    private String branchCode;
    private OffsetDateTime createdAt;

    // [Hinglish] Ye default constructor ek khali AppUser object create karta hai.
    public AppUser() {
    }

    // [Hinglish] Ye constructor username, fullName, role, email aur branchCode set karke AppUser banata hai aur createdAt ko current time par set karta hai.
    public AppUser(String username, String fullName, UserRole role, String email, String branchCode) {
        this.username = username;
        this.fullName = fullName;
        this.role = role;
        this.email = email;
        this.branchCode = branchCode;
        this.createdAt = OffsetDateTime.now();
    }

    // [Hinglish] Niche diye gaye getters aur setters AppUser ki properties (userId, username, fullName, role, email, branchCode, createdAt) ko read aur update karne ke liye hain.
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // [Hinglish] Ye method AppUser object ki main details (userId, username, fullName, role, email) ka readable string representation return karta hai.
    @Override
    public String toString() {
        return "AppUser{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", fullName='" + fullName + '\'' +
                ", role=" + role +
                ", email='" + email + '\'' +
                '}';
    }
}
