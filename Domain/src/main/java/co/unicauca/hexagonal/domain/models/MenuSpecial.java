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
    private int idMenuSpecial;
    
    /**
     * identificador del restaurante al que esta asociado
     */
    private int idRestaurant;
    
    private List<DishSpecial> dishSpecials;
    
    public MenuSpecial() {}

    /**
     * constructor parametrizado
     * @param idMenuSpecial identificador del menu
     * @param idRestaurant identificador del restaurante al que esta asociado
     */
    public MenuSpecial(int idMenuSpecial, int idRestaurant) {
        this.idMenuSpecial = idMenuSpecial;
        this.idRestaurant = idRestaurant;
        this.dishSpecials = new ArrayList<>();
    }

    /**
     * Getter y setter
     * @return 
     */
    public int getIdMenuSpecial() {
        return idMenuSpecial;
    }

    public void setIdMenuSpecial(int idMenuSpecial) {
        this.idMenuSpecial = idMenuSpecial;
    }

    public int getIdRestaurant() {
        return idRestaurant;
    }

    public void setIdRestaurant(int idRestaurant) {
        this.idRestaurant = idRestaurant;
    } 
    
    public List<DishSpecial> getDishSpecials() {
        return this.dishSpecials;
    }
    
    public void setDishSpecials(DishSpecial dishSpecial) {
        this.dishSpecials.add(dishSpecial);
    }
}