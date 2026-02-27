package com.forms.claim.service;

import com.forms.claim.dto.ClaimResponse;

/**
 * Service interface for claim operations
 */
public interface ClaimService {

    /**
     * Get claim by claim ID
     * 
     * @param claimId The claim ID
     * @return Claim response
     */
    ClaimResponse getClaimById(String claimId);
}
