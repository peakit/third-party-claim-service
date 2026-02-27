package com.forms.claim.service;

import com.forms.claim.dto.ClaimResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Implementation of ClaimService
 * Uses in-memory mock data for demonstration
 */
@Slf4j
@Service
public class ClaimServiceImpl implements ClaimService {

    private final Map<String, ClaimResponse> claimDatabase;

    public ClaimServiceImpl() {
        // Initialize with mock claim data
        this.claimDatabase = new HashMap<>();
        initializeMockData();
    }

    @Override
    public ClaimResponse getClaimById(String claimId) {
        log.info("Fetching claim with ID: {}", claimId);

        ClaimResponse claim = claimDatabase.get(claimId);

        if (claim == null) {
            log.warn("Claim not found for ID: {}", claimId);
            // Return null or throw exception - for now return null
            return null;
        }

        log.debug("Found claim: {}", claim);
        return claim;
    }

    /**
     * Initialize mock claim data
     */
    private void initializeMockData() {
        claimDatabase.put("CUST_001", ClaimResponse.builder()
                .claimCount(3)
                .build());
        log.info("Initialized mock claim database with {} claims", claimDatabase.size());
    }

}
