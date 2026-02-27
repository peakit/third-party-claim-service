package com.forms.claim.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response from resolver service (maps to SAL ResolverResponse)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResolverResponse {
    private boolean success;
    private String message;
    private String resKey;
    private String value;
    private String timestamp;
}
