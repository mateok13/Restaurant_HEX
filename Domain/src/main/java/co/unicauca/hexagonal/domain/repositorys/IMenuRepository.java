package co.unicauca.hexagonal.domain.repositorys;

import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface IMenuRepository {
    /**
     * lista el menu del dia
     * @param idRes identificador del restaurante
     * @param dia
     * @return 
     */
    public List<MenuDay> getListMenuDay(int idRestaurant, String dayOfWeek);
    /**
     * lista el menu de platos especiales
     * @param idRes identificador del restaurante
     * @return 
     */
    public List<MenuSpecial> getListMenuSpecialByRestaurant(int idRestaurant);
    
    /**
     * lista todos las raciones o platos del dia de la base de datos
     * @param idRes identificador del restaurante
     * @return 
     */
    public List<MenuDay> getListMenuDayAll(int idRestaurant);
}