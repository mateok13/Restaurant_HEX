package co.unicauca.hexagonal.application.output;

import co.unicauca.hexagonal.domain.models.Resource;

/**
 *
 * @author fallen
 */
public interface ResourceGatewayIntPort {
    public Resource getResource(String pathResource);
}