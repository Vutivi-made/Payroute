package com.payroute.payment_authorization_simulators.dto;

import com.payroute.payment_authorization_simulators.enums.DeclineReason;

public class PaymentResponse {
    private boolean approved;

    private String authorizationCode;

    private String message;

    private DeclineReason declineReason;

    public PaymentResponse(boolean approved, String authorizationCode, String message, DeclineReason declineReason) {
        this.approved = approved;
        this.authorizationCode = authorizationCode;
        this.message = message;
        this.declineReason = declineReason;
    }

    public PaymentResponse() {
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public String getAuthorizationCode() {
        return authorizationCode;
    }

    public void setAuthorizationCode(String authorizationCode) {
        this.authorizationCode = authorizationCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public DeclineReason getDeclineReason() {
        return declineReason;
    }

    public void setDeclineReason(DeclineReason declineReason) {
        this.declineReason = declineReason;
    }
}
