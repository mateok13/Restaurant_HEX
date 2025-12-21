package co.unicauca.hexagonal.domain.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un menu que corresponde a un dia y esta asociado a un los resturantes
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class MenuDay {
    
    /**
     * identificador del menu.
     */
    private int idMenuDay;
    
    /**
     * dia de la semana al que se encuentra asociado
     */
    private DayOfWeekEnum dayOfWeek;
    
    /**
     * identificador del restaurante al que se asocia.
     */
    private int idRestaurant;
    
    private List<PortionDay> portions;
    
    private String typeMenu;

    public MenuDay() {}
    
    /**
     * constructor parametrizado
     * @param idMenuDay idntificador del menu
     * @param dayOfWeek dia de la semana que representa
     * @param idRestaurant  identificador del restaurante al que esta asociado
     */
    public MenuDay(int idMenuDay, DayOfWeekEnum dayOfWeek, int idRestaurant) {
        this.idMenuDay = idMenuDay;
        this.dayOfWeek = dayOfWeek;
        this.idRestaurant = idRestaurant;
        this.portions = new ArrayList<>();
        this.typeMenu = null;
    }

    /**
     * Getter y setter
     * @return 
     */
    public int getIdMenuDay() {
        return idMenuDay;
    }

    public void setIdMenuDay(int idMenuDay) {
        this.idMenuDay = idMenuDay;
    }

    public DayOfWeekEnum getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeekEnum dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public int getIdRestaurant() {
        return idRestaurant;
    }

    public void setIdRestaurant(int idRestaurant) {
        this.idRestaurant = idRestaurant;
    }
    
    public List<PortionDay> getPortions() {
        return this.portions;
    }
    
    public void addPortions(PortionDay portionDay) {
        this.portions.add(portionDay);
    }
    
    public String getTypeMenu() {
        return this.typeMenu;
    }
    
    public void setTypeMenu(String typeMenu) {
        this.typeMenu = typeMenu;
    }
}