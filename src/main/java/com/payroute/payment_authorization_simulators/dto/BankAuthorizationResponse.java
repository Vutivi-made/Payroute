package com.payroute.payment_authorization_simulators.dto;

import com.payroute.payment_authorization_simulators.enums.DeclineReason;

public class BankAuthorizationResponse {

    private boolean approved;
    private String authorizationCode;
    private DeclineReason declineReason;

    public BankAuthorizationResponse() {
    }

    public BankAuthorizationResponse(boolean approved,
                                     String authorizationCode,
                                     DeclineReason declineReason) {
        this.approved = approved;
        this.authorizationCode = authorizationCode;
        this.declineReason = declineReason;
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

    public DeclineReason getDeclineReason() {
        return declineReason;
    }

    public void setDeclineReason(DeclineReason declineReason) {
        this.declineReason = declineReason;
    }
}