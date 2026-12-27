package za.co.watchdog.features.incidentManagement.presentation.model.incident;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import za.co.watchdog.common.domain.model.IncidentStatus;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.dto.*;

import java.time.Instant;

@Builder
public record IncidentResponseDto(
        Long incidentId,
        @JsonProperty("patrol")
        PatrolDto patrolDto,
        @JsonProperty("vehicle")
        VehicleDto vehicleDto,
        IncidentStatus incidentStatus,
        Instant createdAt
) {

}
