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
    private int idMenu;
    /**
     * dia de la semana al que se encuentra asociado
     */
    private DayOfWeekEnum diaSem;
    /**
     * identificador del restaurante al que se asocia.
     */
    private int resId;
    
    private List<PortionDay> portions;
    
    private String typeMenu;

    public MenuDay() {}
    /**
     * constructor parametrizado
     * @param idMenu idntificador del menu
     * @param diaSem dia de la semana que representa
     * @param resId  identificador del restaurante al que esta asociado
     */
    public MenuDay(int idMenu, DayOfWeekEnum diaSem, int resId) {
        this.idMenu = idMenu;
        this.diaSem = diaSem;
        this.resId = resId;
        this.portions = new ArrayList<>();
        this.typeMenu = null;
    }

    /**
     * Getter y setter
     * @return 
     */
    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public DayOfWeekEnum getDiaSem() {
        return diaSem;
    }

    public void setDiaSem(DayOfWeekEnum diaSem) {
        this.diaSem = diaSem;
    }

    public int getResId() {
        return resId;
    }

    public void setResId(int resId) {
        this.resId = resId;
    }
    
    public List<PortionDay> getPortions() {
        return this.portions;
    }
    
    public void setPortions(PortionDay portionDay) {
        this.portions.add(portionDay);
    }
    
    public String getTypeMenu() {
        return this.typeMenu;
    }
    
    public void setTypeMenu(String typeMenu) {
        this.typeMenu = typeMenu;
    }
}