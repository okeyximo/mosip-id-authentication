package io.mosip.authentication.common.service.impl.healthDetails;

import java.util.HashMap;
import java.util.Map;

import io.mosip.authentication.core.health.dto.HealthDetailsResponse;
import io.mosip.authentication.core.spi.health.service.HealthDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.info.BuildProperties;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;


/**
 * Health Details Service Implementation
 * 
 * @author Okey
 */
@Service
public class HealthDetailsServiceImpl implements HealthDetailsService {

    @Autowired
    private Environment environment;

    /**
     * Get health details with metadata and configuration
     * 
     * @param healthStatus configured health status
     * @param configurableProperty configured property value
     * @param buildProperties build info
     * @return HealthDetailsResponse
     */
    public HealthDetailsResponse getHealthDetails(String healthStatus,
                                                  String configurableProperty,
                                                  BuildProperties buildProperties) {
        HealthDetailsResponse response = new HealthDetailsResponse();
        response.setStatus(healthStatus.toUpperCase());
        response.setConfigurableProperty(configurableProperty);
        response.setMetadata(buildMetadata(buildProperties));
        
        return response;
    }

    /**
     * Build application metadata
     * 
     * @param buildProperties build info
     * @return metadata map
     */
    private Map<String, String> buildMetadata(BuildProperties buildProperties) {
        Map<String, String> metadata = new HashMap<>();
        
        metadata.put("serviceName", "id-authentication-service");
        metadata.put("environment", getActiveProfile());
        
        if (buildProperties != null) {
            metadata.put("version", buildProperties.getVersion());
            metadata.put("buildTimestamp", buildProperties.getTime().toString());
        } else {
            metadata.put("version", "unknown");
            metadata.put("buildTimestamp", "unknown");
        }
        
        return metadata;
    }

    /**
     * Get active Spring profile
     * 
     * @return active profile
     */
    private String getActiveProfile() {
        String[] activeProfiles = environment.getActiveProfiles();
        return activeProfiles.length > 0 ? activeProfiles[0] : "default";
    }
}