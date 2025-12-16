package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.Resource;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class ResourceService extends ManageAccessSocket {

    public byte[] getResource(String pathResource) {
        byte[] resource = null;
        Resource resourceRequest = new Resource();
        resourceRequest.setNombre(pathResource);
        var protocolRequest = new Protocol<Resource>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("resource");
        protocolRequest.setPayload(resourceRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Resource>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        resource = convertJsonToDTo(responseJson, byte[].class);
        return resource;
    }
}