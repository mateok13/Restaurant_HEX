package co.unicauca.hexagonal.domain.repositorys;

import co.unicauca.hexagonal.domain.models.Restaurant;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface IRestaurantRepository {
    
    public List<Restaurant> getAllRestaurant();
    
    /**
     * Obtiene un restaurante basado en el codigo
     * @param id clave del restaurante a recuperar
     * @return string con la informacion necesaria para construir un restaurante
     */
    public Restaurant getRestaurant(int idRestaurant);
    
    /**
     * almacena un restaurante en la base de datos
     * @param res resgistro a almacenar
     * @return respuesta sobre la operacion
     */
    public Restaurant saveRestaurant(Restaurant restaurant);    
}