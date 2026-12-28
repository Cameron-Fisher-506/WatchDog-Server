package za.co.watchdog.features.incidentManagement.data.local.dataSource;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;
import za.co.watchdog.common.data.local.common.DatabaseResponse;
import za.co.watchdog.common.data.local.database.dao.*;
import za.co.watchdog.common.data.local.database.model.*;
import za.co.watchdog.common.domain.model.IncidentStatus;
import za.co.watchdog.common.domain.model.VehicleStatus;
import za.co.watchdog.features.incidentManagement.data.local.mapper.IncidentManagementIncidentTrackingMapper;
import za.co.watchdog.features.incidentManagement.domain.model.IncidentTracking;

import java.util.List;
import java.util.Optional;

@Component
public class IncidentManagementLocalDataSourceImpl implements IncidentManagementLocalDataSource {
    private final IncidentDao incidentDao;
    private final AddressDao addressDao;
    private final ClientDao clientDao;
    private final PatrolVehicleDao patrolVehicleDao;
    private final AdminDao adminDao;
    private final IncidentTrackingDao incidentTrackingDao;
    private final EntityManager entityManager;
    private final IncidentManagementIncidentTrackingMapper incidentManagementIncidentTrackingMapper;

    IncidentManagementLocalDataSourceImpl(
            IncidentDao incidentDao,
            AddressDao addressDao,
            ClientDao clientDao,
            PatrolVehicleDao patrolVehicleDao,
            AdminDao adminDao,
            IncidentTrackingDao incidentTrackingDao,
            EntityManager entityManager,
            IncidentManagementIncidentTrackingMapper incidentManagementIncidentTrackingMapper
    ) {
        this.incidentDao = incidentDao;
        this.addressDao = addressDao;
        this.clientDao = clientDao;
        this.patrolVehicleDao = patrolVehicleDao;
        this.adminDao = adminDao;
        this.incidentTrackingDao = incidentTrackingDao;
        this.entityManager = entityManager;
        this.incidentManagementIncidentTrackingMapper = incidentManagementIncidentTrackingMapper;
    }

    @Override
    public DatabaseResponse<IncidentEntity> saveIncidentEntity(IncidentEntity incidentEntity) {
        try {
            return DatabaseResponse.success(incidentDao.save(incidentEntity));
        } catch(Exception e) {
            return DatabaseResponse.error(e.getMessage());
        }
    }

    @Override
    public DatabaseResponse<ClientEntity> fetchClientByUserId(Long userId) {
        try {
            return DatabaseResponse.success(clientDao.findByUserId(userId));
        } catch (Exception e) {
            return DatabaseResponse.error(e.getMessage());
        }
    }

    @Override
    public Optional<AdminEntity> fetchAdminByUserId(Long userId) {
        try {
            return Optional.of(adminDao.findByUserId(userId));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<PatrolVehicleEntity> fetchPatrolVehicleByZoneIdAndVehicleStatus(Long zoneId, VehicleStatus vehicleStatus) {
        try {
            return Optional.of(patrolVehicleDao.findPatrolVehicleByZoneIdAndVehicleStatus(zoneId, vehicleStatus));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<AddressEntity> fetchAddressById(Long addressId) {
        try {
            return addressDao.findById(addressId);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<List<IncidentEntity>> fetchActiveIncidentsBySecurityCompanyId(Long securityCompanyId) {
        try {
            final List<IncidentEntity> result = incidentDao.findActiveIncidentsBySecurityCompanyId(securityCompanyId, List.of(IncidentStatus.CANCELLED, IncidentStatus.RESOLVED));
            return Optional.of(result);
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public DatabaseResponse<IncidentTracking> saveIncidentTracking(IncidentTracking incidentTracking) {
        try {
            IncidentEntity incidentEntity = entityManager.getReference(IncidentEntity.class, incidentTracking.getIncidentId());
            IncidentTrackingEntity incidentTrackingEntity = incidentManagementIncidentTrackingMapper.mapToIncidentTrackingEntity(incidentTracking, incidentEntity);
            IncidentTracking result = incidentManagementIncidentTrackingMapper.mapToIncidentTracking(incidentTrackingDao.save(incidentTrackingEntity));
            return DatabaseResponse.success(result);
        } catch (Exception e) {
            return DatabaseResponse.error(e.getMessage());
        }
    }
}
