package co.unicauca.hexagonal.domain.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un menu de platos especiales
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class MenuSpecial {
    /**
     * identificador del menu
     */
    private int id;
    /**
     * identificador del restaurante al que esta asociado
     */
    private int res_id;
    
    private List<DishSpecial> dishSpecials;
    
    public MenuSpecial() {}

    /**
     * constructor parametrizado
     * @param id identificador del menu
     * @param res_id identificador del restaurante al que esta asociado
     */
    public MenuSpecial(int id, int res_id) {
        this.id = id;
        this.res_id = res_id;
        this.dishSpecials = new ArrayList<>();
    }

    /**
     * Getter y setter
     * @return 
     */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRes_id() {
        return res_id;
    }

    public void setRes_id(int res_id) {
        this.res_id = res_id;
    } 
    
    public List<DishSpecial> getDishSpecials() {
        return this.dishSpecials;
    }
    
    public void setDishSpecials(DishSpecial dishSpecial) {
        this.dishSpecials.add(dishSpecial);
    }
}
