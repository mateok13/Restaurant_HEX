package co.unicauca.hexagonal.domain.repositorys;

import co.unicauca.hexagonal.domain.models.Client;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface IClientRepository {
    
    public Client registerClient(Client client);
    
    /**
     * Obtiene un ciente basado en el id
     * @param idClient
     * @return retorna un estring con la informacion necesaria para construir un cliente
     */
    public Client getClientById(int idClient);
    
    public List<Client> getAllClients();
}