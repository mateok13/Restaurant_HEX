package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.ResourceGatewayIntPort;
import co.unicauca.hexagonal.domain.models.Resource;
import co.unicauca.hexagonal.domain.repositorys.IResourceRepository;

/**
 *
 * @author fallen
 */
public class ResourceGatewayImplAdapter implements ResourceGatewayIntPort {
    
    private IResourceRepository resourceRepository;
    
    public ResourceGatewayImplAdapter(IResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    @Override
    public Resource getResource(String pathResource) {
        return this.resourceRepository.getResource(pathResource);
    }
}