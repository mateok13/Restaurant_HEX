package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.domain.caseuses.ResourceCaseUseIntPort;
import co.unicauca.hexagonal.application.input.ResourceCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.Resource;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.ResourceGatewayImplAdapter;
import com.google.gson.reflect.TypeToken;
import java.awt.Component;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class ResourceServiceServer implements IProcessService {
    
    private final ResourceCaseUseIntPort resourceCaseUseIntPort;

    public ResourceServiceServer() {
        var resourceRepository = FactoryRepository.getInstance().getResourceRepository();
        var ResourceGatewayIntPort = new ResourceGatewayImplAdapter(resourceRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.resourceCaseUseIntPort = new ResourceCaseUseAdapter(ResourceGatewayIntPort, manageResultIntPort);
    }

    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("resource");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<Resource>) convertJsonToDTo(requestJson, new TypeToken<Protocol<Resource>>(){}.getType());
        System.out.println("Process request before called service " + requestJson);
        byte [] responseDto = null;
        
        if (requestDto.getAction().equals("GET")) {
            responseDto = this.resourceCaseUseIntPort.getResource(requestDto.getPayload().getNombre());
        }
        
        var responseJson = responseDto != null 
                ? convertDtoToJson(responseDto) 
                : null;
        
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}