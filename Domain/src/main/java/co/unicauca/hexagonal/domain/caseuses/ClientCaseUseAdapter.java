package co.unicauca.hexagonal.domain.caseuses;

import co.unicauca.hexagonal.application.input.ClientCaseUseIntPort;
import co.unicauca.hexagonal.application.output.ClientGatewayIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import co.unicauca.hexagonal.domain.models.Client;
import java.util.List;

/**
 *
 * @author fallen
 */
public class ClientCaseUseAdapter implements ClientCaseUseIntPort {
    
    private ClientGatewayIntPort clientGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;
    
    public ClientCaseUseAdapter(
            ClientGatewayIntPort clientGatewayIntPort,
            ManageResultIntPort manageResultIntPort
    ) {
        this.clientGatewayIntPort = clientGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public Client saveClient(Client client) {
        Client clientSaved = this.clientGatewayIntPort.saveClient(client);
        if (clientSaved == null) {
            this.manageResultIntPort.returnResultErrorNotFound("El cliente no se pudo guardar correctamente");
        }
        
        return clientSaved;
    }

    @Override
    public Client loginClient(Client client) {
        List<Client> allClients = this.clientGatewayIntPort.getClients();
        
        if (allClients == null || allClients.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay clientes registrados");
            this.manageResultIntPort.mapperResultExceptionInLogger(this.getClass().getName(), new Exception("Clients not found"));
            return null;
        }
        
        List<Client> clientsFound = allClients
                .stream()
                .filter(clientFilter -> 
                        client.getNombre().equals(clientFilter.getNombre()) 
                                && client.getContrasenia().equals(clientFilter.getContrasenia())).toList();
        
        
        if(clientsFound.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("El usuario o la contrasenia no son correctos, intenta nuevamente");
            this.manageResultIntPort.mapperResultExceptionInLogger(this.getClass().getName(), new Exception("User not found"));
            return null;
        }
        
        return this.clientGatewayIntPort.getClient(clientsFound.getFirst().getIdCliente());
    }
}