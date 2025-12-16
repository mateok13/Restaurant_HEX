package co.unicauca.hexagonal.domain.repositorys;

import co.unicauca.hexagonal.domain.models.DishSpecial;

/**
 * Interface del repositorio de platos, usarla mediante inyeccion de dependencias
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public interface IDishSpecialRepository {
    /**
     * Obtiene el menu de plato especial por restaurante agregado
     * @param idRes identificador del restaurante
     * @return 
     */
    public DishSpecial getMenuSpecialByRestaurant(int idRestaurant);

    /**
     * almacena un plato especialen la base de datos
     * @param plato registro a almacenar
     * @return respuesta sobre la operacion
     */
    public DishSpecial saveDishSpecial(DishSpecial dishSpecial);

    /**
     * hace un update sobre la tabla platoEspecial
     * @param plato informacion a modificar
     * @return 
     */
    public DishSpecial updateDishSpecial(DishSpecial dishSpecial, int idDishSpecial);
    
    /**
     * borrar un plato especial de la base de datos
     * @param plae_id identificador del plato
     * @return respuesta de exito o fracaso sobre la operacion
     */
    public boolean deleteDishSpecial(int idDishSpecial);
}
