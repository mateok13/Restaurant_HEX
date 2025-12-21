package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.Restaurant;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class RestaurantService extends ManageAccessSocket {

    public Restaurant saveRestaurant(Restaurant restaurant) {
        Restaurant restaurantSaved = null;
        Protocol protocolRequest = new Protocol<Restaurant>();
        protocolRequest.setAction("POST");
        protocolRequest.setPayload(restaurant);
        protocolRequest.setResource("restaurant");
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Restaurant>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        restaurantSaved = responseJson != null 
                ? convertJsonToDTo(responseJson, Restaurant.class)
                : null;
        return restaurantSaved;
    }
    
    public Restaurant getRestaurant(int idRestaurant) {
        Restaurant restaurantSaved = null;
        var restaurantSend = new Restaurant();
        restaurantSend.setIdRestaurant(idRestaurant);
        Protocol protocolRequest = new Protocol<Integer>();
        protocolRequest.setAction("GET");
        protocolRequest.setPayload(restaurantSend);
        protocolRequest.setResource("restaurant");
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Restaurant>>(){}.getType());;
        var responseJson = this.procesarConexion(requestJson);
        restaurantSaved = responseJson != null 
                ? convertJsonToDTo(responseJson, Restaurant.class)
                : null;
        return restaurantSaved;
    }
    
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurantsList = new ArrayList<>();
        Protocol protocolRequest = new Protocol<Restaurant>();
        protocolRequest.setAction("GET");
        protocolRequest.setPayload(null);
        protocolRequest.setResource("restaurant");
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Restaurant>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        restaurantsList = responseJson != null 
                ? convertJsonToDTo(responseJson, new TypeToken<List<Restaurant>>(){}.getType())
                : null;
        return restaurantsList;
    }
    
    public List<Restaurant> getRestaurantsByClient(int idClient) {
        List<Restaurant> restaurantsList = new ArrayList<>();
        var restaurant = new Restaurant();
        restaurant.setIdClient(idClient);
        Protocol protocolRequest = new Protocol<Restaurant>();
        protocolRequest.setAction("GET");
        protocolRequest.setPayload(restaurant);
        protocolRequest.setResource("restaurant");
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Restaurant>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        restaurantsList = responseJson != null 
                ? convertJsonToDTo(responseJson, new TypeToken<List<Restaurant>>(){}.getType())
                : null;
        return restaurantsList;
    }

    public List<Restaurant> getRestaurantByType(String typeCode) {
        List<Restaurant> restaurantsList = new ArrayList<>();
        var restaurantRequest = new Restaurant();
        restaurantRequest.setCode(typeCode);
        Protocol protocolRequest = new Protocol<Restaurant>();
        protocolRequest.setAction("GET");
        protocolRequest.setPayload(restaurantRequest);
        protocolRequest.setResource("restaurant");
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Restaurant>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        restaurantsList = responseJson != null 
                ? convertJsonToDTo(responseJson, new TypeToken<List<Restaurant>>(){}.getType())
                : null;
        
        return restaurantsList;
    }
}