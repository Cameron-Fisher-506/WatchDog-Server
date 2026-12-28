package za.co.watchdog.features.incidentManagement.data.repository;

import org.springframework.stereotype.Component;
import za.co.watchdog.common.data.local.common.DatabaseResponse;
import za.co.watchdog.common.data.local.database.model.*;
import za.co.watchdog.common.domain.model.VehicleStatus;
import za.co.watchdog.features.incidentManagement.data.local.dataSource.IncidentManagementLocalDataSource;
import za.co.watchdog.features.incidentManagement.data.local.mapper.IncidentManagementAdminMapper;
import za.co.watchdog.features.incidentManagement.data.local.mapper.IncidentManagementClientMapper;
import za.co.watchdog.features.incidentManagement.data.local.mapper.IncidentManagementIncidentMapper;
import za.co.watchdog.features.incidentManagement.data.local.mapper.IncidentManagementPatrolVehicleMapper;
import za.co.watchdog.features.incidentManagement.domain.model.*;
import za.co.watchdog.features.incidentManagement.domain.repository.IncidentManagementRepository;

import java.util.List;
import java.util.Optional;

@Component
public class IncidentManagementRepositoryImpl implements IncidentManagementRepository {
    private final IncidentManagementLocalDataSource incidentManagementLocalDataSource;
    private final IncidentManagementIncidentMapper incidentManagementIncidentMapper;
    private final IncidentManagementClientMapper incidentManagementClientMapper;
    private final IncidentManagementPatrolVehicleMapper incidentManagementPatrolVehicleMapper;
    private final IncidentManagementAdminMapper incidentManagementAdminMapper;

    IncidentManagementRepositoryImpl(
            IncidentManagementLocalDataSource incidentManagementLocalDataSource,
            IncidentManagementIncidentMapper incidentManagementIncidentMapper,
            IncidentManagementClientMapper incidentManagementClientMapper,
            IncidentManagementPatrolVehicleMapper incidentManagementPatrolVehicleMapper,
            IncidentManagementAdminMapper incidentManagementAdminMapper
    ) {
        this.incidentManagementLocalDataSource = incidentManagementLocalDataSource;
        this.incidentManagementIncidentMapper = incidentManagementIncidentMapper;
        this.incidentManagementClientMapper = incidentManagementClientMapper;
        this.incidentManagementPatrolVehicleMapper = incidentManagementPatrolVehicleMapper;
        this.incidentManagementAdminMapper = incidentManagementAdminMapper;
    }

    @Override
    public Optional<Incident> saveIncident(Incident incident) {
        DatabaseResponse<IncidentEntity> databaseResponse = incidentManagementLocalDataSource.saveIncidentEntity(incidentManagementIncidentMapper.mapToIncidentEntity(incident));
        switch (databaseResponse) {
            case DatabaseResponse.Success<IncidentEntity> success -> {
                return Optional.of(incidentManagementIncidentMapper.mapToIncident(success.data()));
            }

            case DatabaseResponse.Error<IncidentEntity> error -> {
                return Optional.empty();
            }
        }
    }

    @Override
    public Optional<IncidentTracking> saveIncidentTracking(IncidentTracking incidentTracking) {
        DatabaseResponse<IncidentTracking> databaseResponse = incidentManagementLocalDataSource.saveIncidentTracking(incidentTracking);
        switch (databaseResponse) {
            case DatabaseResponse.Success<IncidentTracking> success -> {
                return Optional.of(success.data());
            }

            case DatabaseResponse.Error<IncidentTracking> error -> {
                return Optional.empty();
            }
        }
    }

    @Override
    public Optional<Client> fetchClientByUserId(Long userId) {
        DatabaseResponse<ClientEntity> databaseResponse = incidentManagementLocalDataSource.fetchClientByUserId(userId);
        switch (databaseResponse) {
            case DatabaseResponse.Success<ClientEntity> success -> {
                return Optional.of(incidentManagementClientMapper.mapToClient(success.data()));
            }

            case DatabaseResponse.Error<ClientEntity> error -> {
                return Optional.empty();
            }
        }
    }

    @Override
    public Optional<Admin> fetchAdminByUserId(Long userId) {
        Optional<AdminEntity> optional = incidentManagementLocalDataSource.fetchAdminByUserId(userId);
        return optional.map(incidentManagementAdminMapper::mapToAdmin);
    }

    @Override
    public Optional<PatrolVehicle> fetchPatrolVehicleByZoneIdAndVehicleStatus(Long zoneId, VehicleStatus vehicleStatus) {
        Optional<PatrolVehicleEntity> optional = incidentManagementLocalDataSource.fetchPatrolVehicleByZoneIdAndVehicleStatus(zoneId, vehicleStatus);
        return optional.map(incidentManagementPatrolVehicleMapper::mapToPatrolVehicle);
    }

    @Override
    public Optional<Address> fetchAddressById(Long addressId) {
        Optional<AddressEntity> optional = incidentManagementLocalDataSource.fetchAddressById(addressId);
        return optional.map(incidentManagementIncidentMapper::mapToAddress);
    }

    @Override
    public Optional<List<Incident>> fetchActiveIncidentsBySecurityCompanyId(Long securityCompanyId) {
        Optional<List<IncidentEntity>> optional = incidentManagementLocalDataSource.fetchActiveIncidentsBySecurityCompanyId(securityCompanyId);
        return optional.map(incidentManagementIncidentMapper::mapToIncidents);
    }
}
