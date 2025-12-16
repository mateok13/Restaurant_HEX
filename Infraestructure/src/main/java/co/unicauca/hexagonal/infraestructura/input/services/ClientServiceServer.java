package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.application.input.ClientCaseUseIntPort;
import co.unicauca.hexagonal.domain.caseuses.ClientCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.Client;
import co.unicauca.hexagonal.domain.models.ClientCryptography;
import co.unicauca.hexagonal.domain.repositorys.IClientRepository;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.ClientGatewayImplAdapter;
import java.awt.Component;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class ClientServiceServer implements IProcessService {
    
    private final ClientCaseUseIntPort clientService;
    
    public ClientServiceServer() {
        IClientRepository clientRepository = FactoryRepository.getInstance().getClientRepository();
        var clientGateway = new ClientGatewayImplAdapter(clientRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.clientService = new ClientCaseUseAdapter(clientGateway, manageResultIntPort);
    }
    
    
    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("client") || resource.equals("login");
    }
    
    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<ClientCryptography>) convertJsonToDTo(requestJson, new TypeToken<Protocol<ClientCryptography>>(){}.getType());
        //saca de request la persona que ha hecho la solicitud, en nuestro caso administrador o comprador
        System.out.println("Process request before called service " + requestJson);
        
        Client responseDto = null;
        if (requestDto.getResource().equals("client") && requestDto.getAction().equals("POST")) {
            responseDto = this.clientService.saveClient((Client) requestDto.getPayload());
        } else if (requestDto.getResource().equals("login") && requestDto.getAction().equals("POST")) {
            responseDto = this.clientService.loginClient(requestDto.getPayload());
        }
        
        var responseJson = responseDto != null 
                ? convertDtoToJson(responseDto)
                : null;
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}