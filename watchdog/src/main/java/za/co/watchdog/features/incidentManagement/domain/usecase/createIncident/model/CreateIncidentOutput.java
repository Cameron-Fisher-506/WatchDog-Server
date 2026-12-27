package za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.model;

import lombok.Builder;
import lombok.Data;
import za.co.watchdog.common.domain.model.IncidentStatus;
import za.co.watchdog.features.incidentManagement.domain.model.PatrolVehicle;

import java.time.Instant;

@Builder
public record CreateIncidentOutput(
        Long incidentId,
        IncidentStatus incidentStatus,
        PatrolOutput patrolOutput,
        VehicleOutput vehicleOutput,
        Instant createdAt
) {
    public record PatrolOutput(
            String officerCode,
            String name,
            String surname,
            String contactNumber
    ) {}

    public record VehicleOutput(
            String plateNumber,
            String model
    ) {}
}
