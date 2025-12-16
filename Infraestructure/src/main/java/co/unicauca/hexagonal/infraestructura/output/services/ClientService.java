package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.Client;
import co.unicauca.hexagonal.domain.models.ClientCryptography;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 * Conexión del Frontend con el backend por el socket
 *
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class ClientService extends ManageAccessSocket {
    
    public Client saveClient(Client client) {
        Client clientSave = null;
        Protocol protocolRequest = new Protocol<ClientCryptography>();
        protocolRequest.setAction("POST");
        protocolRequest.setPayload(client);
        protocolRequest.setResource("client");
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<ClientCryptography>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        clientSave = responseJson != null 
                ? convertJsonToDTo(responseJson, Client.class)
                : null;
        return clientSave;
    }

    public Client loginClient(Client client) {
        Client clientLogin = null;
        Protocol protocolRequest = new Protocol<ClientCryptography>();
        protocolRequest.setAction("POST");
        protocolRequest.setPayload(client);
        protocolRequest.setResource("login");
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<ClientCryptography>>(){}.getType());;
        var responseJson = this.procesarConexion(requestJson);
        clientLogin = responseJson != null 
                ? convertJsonToDTo(responseJson, Client.class)
                : null;
        return clientLogin;
    }
}