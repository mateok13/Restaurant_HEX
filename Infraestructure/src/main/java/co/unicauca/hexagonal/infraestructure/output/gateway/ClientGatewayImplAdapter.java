package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.ClientGatewayIntPort;
import co.unicauca.hexagonal.domain.models.Client;
import co.unicauca.hexagonal.domain.repositorys.IClientRepository;
import java.util.List;

/**
 *
 * @author fallen
 */
public class ClientGatewayImplAdapter implements  ClientGatewayIntPort {
    
    private IClientRepository clientRepository;
    
    public ClientGatewayImplAdapter(IClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public Client saveClient(Client client) {
        return this.clientRepository.registerClient(client);
    }

    @Override
    public Client getClient(int idClient) {
        return this.clientRepository.getClientById(idClient);
    }

    @Override
    public List<Client> getClients() {
        return this.clientRepository.getAllClients();
    }
}