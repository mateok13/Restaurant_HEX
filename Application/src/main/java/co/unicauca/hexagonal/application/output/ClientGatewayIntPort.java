package co.unicauca.hexagonal.application.output;

import co.unicauca.hexagonal.domain.models.Client;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface ClientGatewayIntPort {
    
    public Client saveClient(Client client);
    public Client getClient(int idClient);
    public List<Client> getClients();
}