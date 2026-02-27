package com.forms.claim.controller;

import com.forms.claim.dto.ClaimResponse;
import com.forms.claim.dto.ResolverResponse;
import com.forms.claim.service.ClaimService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * REST controller for claim operations
 */
@Slf4j
@RestController
@RequestMapping("/api/claim")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Third Party Claim Service is healthy");
    }

    /**
     * Get claim by customer ID - Returns ResolverResponse format
     * 
     * @return ResolverResponse with claim data
     */
    @GetMapping
    public ResponseEntity<ResolverResponse> getClaimById() {
        String customerId = "CUST_001";
        log.info("GET request to retrieve claim with customer ID: {}", customerId);

        try {
            ClaimResponse claim = claimService.getClaimById(customerId);

            if (claim == null) {
                log.warn("Claim not found for customer ID: {}", customerId);
                return ResponseEntity.ok(ResolverResponse.builder()
                        .success(false)
                        .message("Claim not found for customerId: " + customerId)
                        .timestamp(Instant.now().toString())
                        .build());
            }
            
            log.debug("Successfully resolved claim count for customerId: {}", customerId);
            return ResponseEntity.ok(ResolverResponse.builder()
                    .success(true)
                    .message("Claim resolved successfully")
                    .value(String.valueOf(claim.getClaimCount()))
                    .timestamp(Instant.now().toString())
                    .build());
        } catch (Exception e) {
            log.error("Error retrieving claim with customer ID: {}", customerId, e);
            return ResponseEntity.ok(ResolverResponse.builder()
                    .success(false)
                    .message("Error resolving claim: " + e.getMessage())
                    .timestamp(Instant.now().toString())
                    .build());
        }
    }
}

