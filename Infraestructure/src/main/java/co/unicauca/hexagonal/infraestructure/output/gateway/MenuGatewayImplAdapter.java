package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.MenuGatewayIntPort;
import co.unicauca.hexagonal.domain.models.DayOfWeekEnum;
import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import co.unicauca.hexagonal.domain.repositorys.IMenuRepository;
import java.util.List;

/**
 *
 * @author fallen
 */
public class MenuGatewayImplAdapter implements MenuGatewayIntPort {
    
    private IMenuRepository menuRepository;

    public MenuGatewayImplAdapter(IMenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    @Override
    public List<MenuDay> getMenuByDay(int idRestaurant, DayOfWeekEnum dayOfWeek) {
        return this.menuRepository.getListMenuDay(idRestaurant, dayOfWeek.toString());
    }

    @Override
    public List<MenuSpecial> getMenuBySpecial(int idRestaurant) {
        return this.menuRepository.getListMenuSpecialByRestaurant(idRestaurant);
    }

    @Override
    public List<MenuDay> getMenuAllDay(int idRestaurant) {
        return this.menuRepository.getListMenuDayAll(idRestaurant);
    }
}