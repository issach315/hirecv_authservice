package com.hirecv.auth.dto.response;

import java.time.LocalDateTime;

/**
 * Employee response DTO
 */
public class EmployeeResponse {

    private Long userId;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private String phoneNumber;
    private Boolean isActive;
    private Boolean isEmailVerified;
    private Long tenantClientId;
    private String tenantClientName;
    private LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;

    // Constructors
    public EmployeeResponse() {
    }

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Boolean getIsEmailVerified() {
        return isEmailVerified;
    }

    public void setIsEmailVerified(Boolean isEmailVerified) {
        this.isEmailVerified = isEmailVerified;
    }

    public Long getTenantClientId() {
        return tenantClientId;
    }

    public void setTenantClientId(Long tenantClientId) {
        this.tenantClientId = tenantClientId;
    }

    public String getTenantClientName() {
        return tenantClientName;
    }

    public void setTenantClientName(String tenantClientName) {
        this.tenantClientName = tenantClientName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(LocalDateTime lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }
}