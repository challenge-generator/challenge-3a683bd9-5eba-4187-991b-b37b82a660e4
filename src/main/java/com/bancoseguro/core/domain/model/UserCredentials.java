package com.bancoseguro.core.domain.model;

import java.util.Objects;
import java.util.regex.Pattern;

public record UserCredentials(
    String username,
    String password,
    String role,
    boolean accountLocked,
    boolean credentialsExpired) {

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
        "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$");

    public UserCredentials {
        Objects.requireNonNull(username, "Username cannot be null");
        Objects.requireNonNull(password, "Password cannot be null");
        Objects.requireNonNull(role, "Role cannot be null");
        if (username.isBlank() || password.isBlank() || role.isBlank()) {
            throw new IllegalArgumentException("Username, password, and role cannot be blank");
        }
        if (!isPasswordValid(password)) {
            throw new IllegalArgumentException("Password does not meet security requirements");
        }
    }

    private boolean isPasswordValid(String password) {
        return PASSWORD_PATTERN.matcher(password).matches();
    }

    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }

    public boolean isActive() {
        return !accountLocked && !credentialsExpired;
    }

    public String getMaskedPassword() {
        return "*".repeat(password.length());
    }

    public UserCredentials lockAccount() {
        return new UserCredentials(username, password, role, true, credentialsExpired);
    }

    public UserCredentials expireCredentials() {
        return new UserCredentials(username, password, role, accountLocked, true);
    }
}