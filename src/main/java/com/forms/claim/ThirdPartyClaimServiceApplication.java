package com.forms.claim;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Third Party Claim Service
 * Provides claim data via REST API
 */
@SpringBootApplication
public class ThirdPartyClaimServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThirdPartyClaimServiceApplication.class, args);
    }
}
