package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.models.DayOfWeekEnum;
import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface MenuCaseUseIntPort {
    public List<MenuDay> getMenuByDay(int idRestaurant, DayOfWeekEnum dayOfWeek);
    public List<MenuSpecial> getMenuBySpecial(int idRestaurant);
    public List<MenuDay> getMenuAllDay(int idRestaurant);
}