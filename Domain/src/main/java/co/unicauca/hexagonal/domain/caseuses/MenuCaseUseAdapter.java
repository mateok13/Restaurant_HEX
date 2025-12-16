package co.unicauca.hexagonal.domain.caseuses;

import co.unicauca.hexagonal.application.input.MenuCaseUseIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import co.unicauca.hexagonal.application.output.MenuGatewayIntPort;
import co.unicauca.hexagonal.domain.models.DayOfWeekEnum;
import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import java.util.List;

/**
 *
 * @author fallen
 */
public class MenuCaseUseAdapter implements MenuCaseUseIntPort {
    
    private MenuGatewayIntPort menuGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;

    public MenuCaseUseAdapter(
            MenuGatewayIntPort menuGatewayIntPort, 
            ManageResultIntPort manageResultIntPort
    ) {
        this.menuGatewayIntPort = menuGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public List<MenuDay> getMenuByDay(int idRestaurant, DayOfWeekEnum dayOfWeek) {
        List<MenuDay> menuDayList = this.menuGatewayIntPort.getMenuByDay(idRestaurant, dayOfWeek);
        if (menuDayList == null || menuDayList.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay menu para el dia seleccionado");
            this.manageResultIntPort.mapperResultExceptionInLogger(this.getClass().getName(), new Exception(
                    "Menu by day " + dayOfWeek.toString() +" not found"));
            return null;
        }
        return menuDayList;
    }

    @Override
    public List<MenuSpecial> getMenuBySpecial(int idRestaurant) {
        List<MenuSpecial> menuSpecialList = this.menuGatewayIntPort.getMenuBySpecial(idRestaurant);
        if (menuSpecialList == null || menuSpecialList.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay menu special para el restaurante seleccionado");
            this.manageResultIntPort.mapperResultExceptionInLogger(this.getClass().getName(), new Exception("Menu special not found"));
            return null;
        }
        return menuSpecialList;
    }

    @Override
    public List<MenuDay> getMenuAllDay(int idRestaurant) {
        List<MenuDay> menuAllDayList = this.menuGatewayIntPort.getMenuAllDay(idRestaurant);
        if (menuAllDayList == null || menuAllDayList.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay menus para todos los dias en el restaurante seleccionado");
            this.manageResultIntPort.mapperResultExceptionInLogger(this.getClass().getName(), new Exception("Menu not found"));
            return null;
        }
        return menuAllDayList;
    }
}