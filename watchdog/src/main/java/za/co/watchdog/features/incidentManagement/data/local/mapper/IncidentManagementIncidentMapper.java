package za.co.watchdog.features.incidentManagement.data.local.mapper;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;
import za.co.watchdog.common.data.local.database.model.*;
import za.co.watchdog.features.incidentManagement.domain.model.Address;
import za.co.watchdog.features.incidentManagement.domain.model.Incident;

import java.util.List;

@Component
public class IncidentManagementIncidentMapper {
    private final EntityManager entityManager;

    IncidentManagementIncidentMapper(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public Incident mapToIncident(IncidentEntity incidentEntity) {
        return Incident.builder()
                .incidentId(incidentEntity.getIncidentId())
                .clientId(incidentEntity.getClientEntity() != null ? incidentEntity.getClientEntity().getClientId() : null)
                .incidentStatus(incidentEntity.getIncidentStatus())
                .createdAt(incidentEntity.getCreatedAt())
                .patrolId(incidentEntity.getPatrolEntity() != null ? incidentEntity.getPatrolEntity().getPatrolId() : null)
                .addressId(incidentEntity.getAddressEntity() != null ? incidentEntity.getAddressEntity().getAddressId() : null)
                .securityCompanyId(incidentEntity.getSecurityCompanyEntity() != null ? incidentEntity.getSecurityCompanyEntity().getSecurityCompanyId() : null)
                .build();
    }

    public IncidentEntity mapToIncidentEntity(Incident incident) {
        return IncidentEntity.builder()
                .incidentId(incident.getIncidentId())
                .clientEntity(entityManager.getReference(ClientEntity.class, incident.getClientId()))
                .incidentStatus(incident.getIncidentStatus())
                .triggerSource(incident.getTriggerSource())
                .createdAt(incident.getCreatedAt())
                .patrolEntity(incident.getPatrolId() != null ? entityManager.getReference(PatrolEntity.class, incident.getPatrolId()) : null)
                .addressEntity(incident.getAddressId() != null ? entityManager.getReference(AddressEntity.class, incident.getAddressId()) : null)
                .securityCompanyEntity(incident.getSecurityCompanyId() != null ? entityManager.getReference(SecurityCompanyEntity.class, incident.getSecurityCompanyId()) : null)
                .build();
    }

    public AddressEntity mapToAddressEntity(Address address, Long clientId, Long zoneId) {
        return AddressEntity.builder()
                .latitude(address.latitude())
                .longitude(address.longitude())
                .addressLineOne(address.addressLineOne())
                .addressLineTwo(address.addressLineTwo())
                .suburb(address.suburb())
                .postalCode(address.postalCode())
                .clientEntity(entityManager.getReference(ClientEntity.class, clientId))
                .zoneEntity(entityManager.getReference(ZoneEntity.class, zoneId))
                .build();
    }

    public Address mapToAddress(AddressEntity addressEntity) {
        return Address.builder()
                .latitude(addressEntity.getLatitude())
                .longitude(addressEntity.getLongitude())
                .addressLineOne(addressEntity.getAddressLineOne())
                .addressLineTwo(addressEntity.getAddressLineTwo())
                .suburb(addressEntity.getSuburb())
                .postalCode(addressEntity.getPostalCode())
                .clientId(addressEntity.getClientEntity() != null ? addressEntity.getClientEntity().getClientId() : null)
                .zoneId(addressEntity.getZoneEntity() != null ? addressEntity.getZoneEntity().getZoneId() : null)
                .build();
    }

    public List<Incident> mapToIncidents(List<IncidentEntity> incidentEntities) {
        return incidentEntities
                .stream()
                .map(this::mapToIncident)
                .toList();
    }
}
