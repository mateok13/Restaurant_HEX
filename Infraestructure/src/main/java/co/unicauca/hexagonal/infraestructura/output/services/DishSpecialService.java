package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.DishSpecial;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class DishSpecialService extends ManageAccessSocket {

    public DishSpecial saveDishSpecial(DishSpecial dishSpecial) {
        DishSpecial dishSpecialSaved = null;
        var protocolRequest = new Protocol<DishSpecial>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("dishSpecial");
        protocolRequest.setPayload(dishSpecial);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<DishSpecial>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        dishSpecialSaved = convertJsonToDTo(responseJson, DishSpecial.class);
        return dishSpecialSaved;
    }

    public DishSpecial updateDishSpecial(DishSpecial dishSpecial, int idDishSpecial) {
        DishSpecial dishSpecialUpdated = null;
        dishSpecial.setIdMenuDishSpecial(idDishSpecial);
        var protocolRequest = new Protocol<DishSpecial>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("dishSpecial");
        protocolRequest.setPayload(dishSpecial);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<DishSpecial>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        dishSpecialUpdated = convertJsonToDTo(responseJson, DishSpecial.class);
        return dishSpecialUpdated;
    }

    public boolean deleteDishSpecial(int idDishSpecial) {
        boolean isDeletedDishSpecial = false;
        var dishSpecial = new DishSpecial();
        dishSpecial.setIdMenuDishSpecial(idDishSpecial);
        var protocolRequest = new Protocol<DishSpecial>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("dishSpecial");
        protocolRequest.setPayload(dishSpecial);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<DishSpecial>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        isDeletedDishSpecial = convertJsonToDTo(responseJson, DishSpecial.class) == null ? isDeletedDishSpecial : true;
        
        return isDeletedDishSpecial;
    }
    
    public DishSpecial getMenuSpecialByRestaurant(int idRestaurant) {
        var menuSpecialRequest = new DishSpecial();
        menuSpecialRequest.setRestaurantId(idRestaurant);
        
        var protocolRequest = new Protocol<DishSpecial>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("dishSpecial");
        protocolRequest.setPayload(menuSpecialRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<DishSpecial>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        var menuSpecialFound = convertJsonToDTo(responseJson, DishSpecial.class);
        
        return menuSpecialFound;
    }
}