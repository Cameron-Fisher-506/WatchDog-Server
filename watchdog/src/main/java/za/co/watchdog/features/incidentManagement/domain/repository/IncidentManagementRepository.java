package za.co.watchdog.features.incidentManagement.domain.repository;

import za.co.watchdog.common.data.local.database.model.AdminEntity;
import za.co.watchdog.common.domain.model.VehicleStatus;
import za.co.watchdog.features.incidentManagement.domain.model.*;

import java.util.List;
import java.util.Optional;

public interface IncidentManagementRepository {
    public Optional<Incident> saveIncident(Incident incident);
    public Optional<IncidentTracking> saveIncidentTracking(IncidentTracking incidentTracking);
    public Optional<Client> fetchClientByUserId(Long userId);
    public Optional<Admin> fetchAdminByUserId(Long userId);
    public Optional<PatrolVehicle>  fetchPatrolVehicleByZoneIdAndVehicleStatus(Long zoneId, VehicleStatus vehicleStatus);
    public Optional<Address> fetchAddressById(Long addressId);
    public Optional<List<Incident>> fetchActiveIncidentsBySecurityCompanyId(Long securityCompanyId);
}
