package za.co.watchdog.features.clientManagement.data.local.dataSource;

import za.co.watchdog.common.data.local.common.DatabaseResponse;
import za.co.watchdog.common.data.local.database.model.*;
import za.co.watchdog.common.domain.model.User;
import za.co.watchdog.features.clientManagement.domain.model.Address;
import za.co.watchdog.features.clientManagement.domain.model.Client;
import za.co.watchdog.features.clientManagement.domain.model.Vehicle;

import java.util.Optional;

public interface ClientManagementLocalDataSource {
    public DatabaseResponse<User> fetchUserById(Long userId);
    public Optional<Address> saveAddress(Address address);
    public Optional<Vehicle> fetchVehicleByZoneId(Long zoneId);
    public Optional<Client> saveClient(Client client);
    public Optional<Client> updateClient(Client client);
}
