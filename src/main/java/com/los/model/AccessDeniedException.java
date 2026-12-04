package com.los.model;

/**
 * Thrown when an authenticated user attempts an action forbidden by their assigned UserRole.
 */
// [Hinglish] Ye exception tab throw hota hai jab koi authenticated user aisa action karne ki koshish kare jo uske UserRole ke liye allowed nahi hai.
public class AccessDeniedException extends RuntimeException {

    private final UserRole userRole;
    private final Permission requiredPermission;

    // [Hinglish] Ye constructor custom error message ke saath exception banata hai aur userRole/requiredPermission ko null set karta hai.
    public AccessDeniedException(String message) {
        super(message);
        this.userRole = null;
        this.requiredPermission = null;
    }

    // [Hinglish] Ye constructor userRole aur requiredPermission lekar formatted access denied message ke saath exception initialize karta hai.
    public AccessDeniedException(UserRole userRole, Permission requiredPermission) {
        super(String.format("Access Denied: Role [%s] lacks required permission [%s]", userRole, requiredPermission));
        this.userRole = userRole;
        this.requiredPermission = requiredPermission;
    }

    // [Hinglish] Ye method us user ka role return karta hai jiska access deny hua hai.
    public UserRole getUserRole() {
        return userRole;
    }

    // [Hinglish] Ye method wo required Permission return karta hai jo is action ke liye chahiye thi.
    public Permission getRequiredPermission() {
        return requiredPermission;
    }
}
