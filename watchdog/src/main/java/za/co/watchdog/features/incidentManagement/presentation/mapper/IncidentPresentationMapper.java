package za.co.watchdog.features.incidentManagement.presentation.mapper;

import org.springframework.stereotype.Component;
import za.co.watchdog.features.incidentManagement.domain.model.*;
import za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.model.CreateIncidentInput;
import za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.model.CreateIncidentOutput;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.IncidentRequestDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.IncidentResponseDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.dto.PatrolDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.dto.SecurityCompanyDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.dto.VehicleDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incidentUpdateLocation.IncidentUpdateLocationRequestDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incidentUpdateLocation.IncidentUpdateLocationResponseDto;

@Component
public class IncidentPresentationMapper {
    public CreateIncidentInput mapToCreateIncidentInput(IncidentRequestDto incidentRequestDto) {
        return CreateIncidentInput.builder()
                .triggerSource(incidentRequestDto.getTriggerSource())
                .addressId(incidentRequestDto.getAddressId())
                .build();
    }
    public IncidentResponseDto mapToIncidentResponseDto(CreateIncidentOutput createIncidentOutput) {
        return IncidentResponseDto.builder()
                .incidentId(createIncidentOutput.incidentId())
                .patrolDto(createIncidentOutput.patrolOutput() != null ? mapToPatrolDto(createIncidentOutput.patrolOutput()) : null)
                .incidentStatus(createIncidentOutput.incidentStatus())
                .vehicleDto(createIncidentOutput.vehicleOutput() != null ? mapToVehicleDto(createIncidentOutput.vehicleOutput()) : null)
                .createdAt(createIncidentOutput.createdAt())
                .build();
    }

    public IncidentTracking mapToIncidentTracking(IncidentUpdateLocationRequestDto incidentUpdateLocationRequestDto) {
        return IncidentTracking.builder()
                .incidentId(incidentUpdateLocationRequestDto.getIncidentId())
                .latitude(incidentUpdateLocationRequestDto.getLatitude())
                .longitude(incidentUpdateLocationRequestDto.getLongitude())
                .build();
    }

    public IncidentUpdateLocationResponseDto mapToIncidentUpdateLocationResponseDto(IncidentTracking incidentTracking) {
        return IncidentUpdateLocationResponseDto.builder()
                .incidentId(incidentTracking.getIncidentId())
                .latitude(incidentTracking.getLatitude())
                .longitude(incidentTracking.getLongitude())
                .createdAt(incidentTracking.getCreatedAt())
                .build();
    }

    private PatrolDto mapToPatrolDto(CreateIncidentOutput.PatrolOutput patrolOutput) {
        return PatrolDto.builder()
                .name(patrolOutput.name())
                .surname(patrolOutput.surname())
                .officerCode(patrolOutput.officerCode())
                .contactNumber(patrolOutput.contactNumber())
                .build();
    }

    private VehicleDto mapToVehicleDto(CreateIncidentOutput.VehicleOutput vehicleOutput) {
        return VehicleDto.builder()
                .plateNumber(vehicleOutput.plateNumber())
                .model(vehicleOutput.model())
                .build();
    }

    private SecurityCompanyDto mapToSecurityCompanyDto(SecurityCompany securityCompany) {
        return SecurityCompanyDto.builder()
                .securityCompanyId(securityCompany.securityCompanyId())
                .name(securityCompany.name())
                .contactNumber(securityCompany.contactNumber())
                .build();
    }
}
