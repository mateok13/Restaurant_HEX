package co.unicauca.hexagonal.application.output;

import co.unicauca.hexagonal.domain.models.DishSpecial;

/**
 *
 * @author fallen
 */
public interface DishSpecialGatewayIntPort {
    public DishSpecial getMenuSpecialByRestaurant(int idRestaurant);
    public DishSpecial saveDishSpecial(DishSpecial dishSpecial);
    public DishSpecial updateDishSpecial(DishSpecial dishSpecial, int idDishSpecial);
    public boolean deleteDishSpecial(int idDishSpecial);
}