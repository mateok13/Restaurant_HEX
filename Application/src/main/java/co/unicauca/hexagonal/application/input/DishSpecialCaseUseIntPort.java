package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.models.DishSpecial;

/**
 *
 * @author fallen
 */
public interface DishSpecialCaseUseIntPort {
    public DishSpecial getMenuSpecialByRestaurant(int idRestaurant);
    public DishSpecial saveDishSpecial(DishSpecial dishSpecial);
    public DishSpecial updateDishSpecial(DishSpecial dishSpecial, int idDishSpecial);
    public boolean deleteDishSpecial(int idDishSpecial);
}