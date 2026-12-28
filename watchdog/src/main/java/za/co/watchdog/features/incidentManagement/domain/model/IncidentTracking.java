package za.co.watchdog.features.incidentManagement.domain.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class IncidentTracking {
    private Long incidentId;
    private String longitude;
    private String latitude;
    private Instant createdAt;
}
