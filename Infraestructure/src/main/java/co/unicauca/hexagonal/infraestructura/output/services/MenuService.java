package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.DayOfWeekEnum;
import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class MenuService extends ManageAccessSocket {

    public List<MenuDay> getMenuByDay(int idRestaurant, DayOfWeekEnum dayOfWeek) {
        List<MenuDay> listMenuDay = null;
        MenuDay menu = new MenuDay(0, dayOfWeek, idRestaurant);
        menu.setTypeMenu("MenuDay");
        var protocolRequest = new Protocol<MenuDay>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("menu");
        protocolRequest.setPayload(menu);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<MenuDay>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        listMenuDay = responseJson != null 
                ? convertJsonToDTo(responseJson, new TypeToken<List<MenuDay>>(){}.getType())
                : listMenuDay;
        
        return listMenuDay;
    }

    public List<MenuSpecial> getMenuBySpecial(int idRestaurant) {
        List<MenuSpecial> listMenuSpecial = null;
        MenuDay menu = new MenuDay();
        menu.setIdRestaurant(idRestaurant);
        menu.setTypeMenu("MenuSpecial");
        var protocolRequest = new Protocol<MenuDay>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("menu");
        protocolRequest.setPayload(menu);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<MenuDay>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        listMenuSpecial = responseJson != null 
                ? convertJsonToDTo(responseJson, new TypeToken<List<MenuSpecial>>(){}.getType())
                : listMenuSpecial;
        return listMenuSpecial;
    }

    public List<MenuDay> getMenuAllDay(int idRestaurant) {
        List<MenuDay> listMenuAllDay = null;
        MenuDay menu = new MenuDay();
        menu.setIdRestaurant(idRestaurant);
        menu.setTypeMenu("MenuDay");
        var protocolRequest = new Protocol<MenuDay>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("menu");
        protocolRequest.setPayload(menu);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<MenuDay>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        listMenuAllDay = responseJson != null 
                ? convertJsonToDTo(responseJson, new TypeToken<List<MenuDay>>(){}.getType())
                : listMenuAllDay;
        
        return listMenuAllDay;
    }
}