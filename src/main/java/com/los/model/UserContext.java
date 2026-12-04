package com.los.model;

/**
 * Caller Security Context for Dynamic Role-Based Access Control.
 */
// [Hinglish] Ye class caller ki security context (username, UserRole aur token) hold karti hai taaki Dynamic Role-Based Access Control (RBAC) enforce kiya ja sake.
public class UserContext {

    private final String username;
    private final UserRole role;
    private final String token;

    public static final UserContext SYSTEM = new UserContext("SYSTEM", UserRole.ADMIN, null);
    public static final UserContext DEFAULT_OFFICER = new UserContext("officer_ramesh", UserRole.LOAN_OFFICER, null);

    // [Hinglish] Ye constructor username aur role set karta hai; blank username par "anonymous" aur null role par LOAN_OFFICER fallback use hota hai, aur token null rehta hai.
    public UserContext(String username, UserRole role) {
        this.username = (username != null && !username.trim().isEmpty()) ? username.trim() : "anonymous";
        this.role = (role != null) ? role : UserRole.LOAN_OFFICER;
        this.token = null;
    }

    // [Hinglish] Ye constructor username, role aur auth token ke saath UserContext initialize karta hai; blank username par "anonymous" aur null role par LOAN_OFFICER fallback use hota hai.
    public UserContext(String username, UserRole role, String token) {
        this.username = (username != null && !username.trim().isEmpty()) ? username.trim() : "anonymous";
        this.role = (role != null) ? role : UserRole.LOAN_OFFICER;
        this.token = token;
    }

    // [Hinglish] Caller ka username return karta hai.
    public String getUsername() {
        return username;
    }

    // [Hinglish] Caller ka UserRole return karta hai.
    public UserRole getRole() {
        return role;
    }

    // [Hinglish] Caller ka authentication token return karta hai.
    public String getToken() {
        return token;
    }

    // [Hinglish] Ye method check karta hai ki current user ke role ke paas di gayi Permission hai ya nahi, aur boolean return karta hai.
    public boolean hasPermission(Permission permission) {
        return role != null && role.hasPermission(permission);
    }

    // [Hinglish] Ye method verify karta hai ki user ke paas required Permission hai; agar permission nahi hai to AccessDeniedException throw karta hai.
    public void checkPermission(Permission permission) {
        if (!hasPermission(permission)) {
            throw new AccessDeniedException(role, permission);
        }
    }

    // [Hinglish] UserContext ka username aur role dikhane wala String representation return karta hai (token security ke liye include nahi hota).
    @Override
    public String toString() {
        return "UserContext{" +
                "username='" + username + '\'' +
                ", role=" + role +
                '}';
    }
}
