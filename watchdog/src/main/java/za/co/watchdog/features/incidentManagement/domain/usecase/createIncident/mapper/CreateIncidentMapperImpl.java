package za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.mapper;

import org.springframework.stereotype.Component;
import za.co.watchdog.common.domain.model.IncidentStatus;
import za.co.watchdog.common.domain.model.TriggerSource;
import za.co.watchdog.features.incidentManagement.domain.model.*;
import za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.model.CreateIncidentOutput;

import java.time.Instant;

@Component
public class CreateIncidentMapperImpl implements CreateIncidentMapper {
    @Override
    public CreateIncidentOutput mapToCreateIncidentOutput(Incident incident, PatrolVehicle patrolVehicle) {
        CreateIncidentOutput.PatrolOutput patrolOutput = null;
        CreateIncidentOutput.VehicleOutput vehicleOutput = null;

        if (patrolVehicle != null) {
            if (patrolVehicle.getPatrol() != null) {
                Patrol patrol = patrolVehicle.getPatrol();
                patrolOutput = new CreateIncidentOutput.PatrolOutput(
                        patrol.getOfficerCode(),
                        patrol.getName(),
                        patrol.getSurname(),
                        patrol.getContactNumber()
                );
            }

            if (patrolVehicle.getVehicle() != null) {
                Vehicle vehicle = patrolVehicle.getVehicle();
                vehicleOutput = new CreateIncidentOutput.VehicleOutput(
                        vehicle.getPlateNumber(),
                        vehicle.getModel()
                );
            }
        }

        return CreateIncidentOutput.builder()
                .incidentId(incident.getIncidentId())
                .incidentStatus(incident.getIncidentStatus())
                .createdAt(incident.getCreatedAt())
                .patrolOutput(patrolOutput)
                .vehicleOutput(vehicleOutput)
                .build();
    }
}
