package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.caseuses.ResourceCaseUseIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import co.unicauca.hexagonal.application.output.ResourceGatewayIntPort;
import co.unicauca.hexagonal.domain.models.Resource;

/**
 *
 * @author fallen
 */
public class ResourceCaseUseAdapter implements ResourceCaseUseIntPort {
    
    private ResourceGatewayIntPort resourceGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;
    
    public ResourceCaseUseAdapter(
            ResourceGatewayIntPort resourceGatewayIntPort,
            ManageResultIntPort manageResultIntPort
    ) {
        this.resourceGatewayIntPort = resourceGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public byte[] getResource(String pathResource) {
        Resource resource = this.resourceGatewayIntPort.getResource(pathResource);
        if (resource == null) {
            this.manageResultIntPort.returnResultErrorNotFound("Recurso no encontrado");
            return null;
        }
        
        return resource.getResource();
    }
}