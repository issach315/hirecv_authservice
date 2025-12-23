package com.hirecv.auth.dto.response;

import java.time.LocalDateTime;

/**
 * Client response DTO
 */
public class ClientResponse {

    private Long clientId;
    private String clientName;
    private String clientCode;
    private String clientEmail;
    private String clientPhone;
    private String subscriptionStatus;
    private String subscriptionPlan;
    private LocalDateTime onboardedDate;
    private Boolean isActive;
    private UserBasicInfo clientAdmin;

    // Constructors
    public ClientResponse() {
    }

    // Getters and Setters
    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getClientCode() {
        return clientCode;
    }

    public void setClientCode(String clientCode) {
        this.clientCode = clientCode;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public String getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(String clientPhone) {
        this.clientPhone = clientPhone;
    }

    public String getSubscriptionStatus() {
        return subscriptionStatus;
    }

    public void setSubscriptionStatus(String subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }

    public String getSubscriptionPlan() {
        return subscriptionPlan;
    }

    public void setSubscriptionPlan(String subscriptionPlan) {
        this.subscriptionPlan = subscriptionPlan;
    }

    public LocalDateTime getOnboardedDate() {
        return onboardedDate;
    }

    public void setOnboardedDate(LocalDateTime onboardedDate) {
        this.onboardedDate = onboardedDate;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public UserBasicInfo getClientAdmin() {
        return clientAdmin;
    }

    public void setClientAdmin(UserBasicInfo clientAdmin) {
        this.clientAdmin = clientAdmin;
    }

    /**
     * Nested class for basic user information
     */
    public static class UserBasicInfo {
        private Long userId;
        private String email;
        private String firstName;
        private String lastName;

        public UserBasicInfo() {
        }

        public UserBasicInfo(Long userId, String email, String firstName, String lastName) {
            this.userId = userId;
            this.email = email;
            this.firstName = firstName;
            this.lastName = lastName;
        }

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
    }
}