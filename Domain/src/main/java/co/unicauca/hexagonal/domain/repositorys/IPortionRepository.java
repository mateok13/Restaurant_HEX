package co.unicauca.hexagonal.domain.repositorys;

import co.unicauca.hexagonal.domain.models.PortionDay;

/**
 *
 * @author fallen
 */
public interface IPortionRepository {
    
    
    /**
     * almace una racion del dia en la base de datos
     * @param racion informacion a registrar
     * @param idRestaurante identificador del restaurante
     * @return 
     */
    public PortionDay savePortionDay(PortionDay portionDay, int idRestaurant);
    
    /**
     * hace un update sobre la tabla racion
     * @param racion informacion a modificar
     * @return 
     */
    public PortionDay updatePortionDay(PortionDay portionDay, int idPortionDay);

    /**
     * borrar una racion de la base de datos
     * @param rac_id identificaro de la racion
     * @return respuesta de exito o fracaso sobre la operacion
     */
    public boolean deletePortionDay(int idPortionDay);
}