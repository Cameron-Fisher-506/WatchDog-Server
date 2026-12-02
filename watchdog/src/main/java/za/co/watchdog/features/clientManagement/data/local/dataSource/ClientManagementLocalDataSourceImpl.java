package za.co.watchdog.features.clientManagement.data.local.dataSource;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;
import za.co.watchdog.common.data.local.common.DatabaseResponse;
import za.co.watchdog.common.data.local.database.dao.*;
import za.co.watchdog.common.data.local.database.model.*;
import za.co.watchdog.common.domain.model.User;
import za.co.watchdog.features.clientManagement.data.local.mapper.ClientManagementMapper;
import za.co.watchdog.features.clientManagement.domain.model.Address;
import za.co.watchdog.features.clientManagement.domain.model.Client;
import za.co.watchdog.features.clientManagement.domain.model.Vehicle;

import java.util.Optional;

@Component
public class ClientManagementLocalDataSourceImpl implements ClientManagementLocalDataSource {
    private final ClientDao clientDao;
    private final UserDao userDao;
    private final AddressDao addressDao;
    private final VehicleDao vehicleDao;
    private final EntityManager entityManager;
    private final ClientManagementMapper clientManagementMapper;

    ClientManagementLocalDataSourceImpl(
            ClientDao clientDao,
            UserDao userDao,
            AddressDao addressDao,
            VehicleDao vehicleDao,
            EntityManager entityManager,
            ClientManagementMapper clientManagementMapper
    ) {
        this.clientDao = clientDao;
        this.userDao = userDao;
        this.addressDao = addressDao;
        this.vehicleDao = vehicleDao;
        this.entityManager = entityManager;
        this.clientManagementMapper = clientManagementMapper;
    }

    @Override
    public Optional<Client> saveClient(Client client) {
        try {
            final UserEntity userEntity = entityManager.getReference(za.co.watchdog.common.data.local.database.model.UserEntity.class, client.getUserId());
            final SecurityCompanyEntity securityCompanyEntity = entityManager.getReference(SecurityCompanyEntity.class, client.getSecurityCompanyId());
            final ClientEntity clientEntity = clientManagementMapper.mapToClientEntity(client, userEntity, securityCompanyEntity);
            final ClientEntity result = clientDao.save(clientEntity);
            return Optional.of(clientManagementMapper.mapToClient(result));
        } catch(Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Address> saveAddress(Address address) {
        try {
            final AddressEntity addressEntity = addressDao.save(clientManagementMapper.mapToAddressEntity(address));
            return Optional.of(clientManagementMapper.mapToAddress(addressEntity));
        } catch(Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Vehicle> fetchVehicleByZoneId(Long zoneId) {
        try {
            final VehicleEntity vehicleEntity = vehicleDao.findByZoneId(zoneId);
            return Optional.of(clientManagementMapper.mapToVehicle(vehicleEntity));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public DatabaseResponse<User> fetchUserById(Long userId) {
        try {
            return userDao.findById(userId)
                    .map((userEntity) -> DatabaseResponse.success(clientManagementMapper.mapToUser(userEntity)))
                    .orElseGet(() -> DatabaseResponse.error("Account does not exists."));
        } catch(Exception e) {
            return new DatabaseResponse.Error<>(e.getMessage());
        }
    }
}
