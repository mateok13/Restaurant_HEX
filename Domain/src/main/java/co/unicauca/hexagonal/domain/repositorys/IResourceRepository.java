package co.unicauca.hexagonal.domain.repositorys;

import co.unicauca.hexagonal.domain.models.Resource;

/**
 *
 * @author fallen
 */
public interface IResourceRepository {
    
    /**
     * retorna un recurso en bytes
     * @param nombreClave identificador del recurso
     * @return un arreglo de bytes
     */
    public Resource getResource(String key);
}