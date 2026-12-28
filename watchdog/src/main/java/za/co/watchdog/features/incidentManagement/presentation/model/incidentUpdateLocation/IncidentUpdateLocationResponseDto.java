package za.co.watchdog.features.incidentManagement.presentation.model.incidentUpdateLocation;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class IncidentUpdateLocationResponseDto {
    private Long incidentId;
    private String latitude;
    private String longitude;
    private Instant createdAt;
}
