package io.mosip.authentication.service.controller;

import io.mosip.authentication.core.health.dto.HealthDetailsResponse;
import io.mosip.authentication.core.spi.health.service.HealthDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.info.BuildProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Health Details Controller for service health monitoring
 *
 * @author MOSIP
 */
@RestController
@RequestMapping("/api/v1")
@Tag(name = "health-details", description = "Health Details API")
public class HealthDetailsController {

    @Autowired
    private HealthDetailsService healthDetailsService;

    @Autowired(required = false)
    private BuildProperties buildProperties;

    @Value("${mosip.id.auth.health.status:UP}")
    private String healthStatus;

    @Value("${mosip.id.auth.someConfig:default-value}")
    private String configurableProperty;

    /**
     * Get service health details
     *
     * @return HealthDetailsResponse with service status and metadata
     */
    @GetMapping("/health/details")
    @Operation(summary = "Get service health details", description = "Returns service health status, metadata and configurable properties")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = HealthDetailsResponse.class))),
        @ApiResponse(responseCode = "503", description = "Service Unavailable")
    })
    public ResponseEntity<HealthDetailsResponse> getHealthDetails() {
        HealthDetailsResponse response = healthDetailsService.getHealthDetails(
            healthStatus, configurableProperty, buildProperties);

        if ("DOWN".equalsIgnoreCase(healthStatus)) {
            return ResponseEntity.status(503).body(response);
        }

        return ResponseEntity.ok(response);
    }
}