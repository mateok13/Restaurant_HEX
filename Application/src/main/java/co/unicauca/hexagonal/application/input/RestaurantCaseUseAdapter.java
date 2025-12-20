package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.caseuses.RestaurantCaseUseIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import co.unicauca.hexagonal.application.output.RestaurantGatewayIntPort;
import co.unicauca.hexagonal.domain.models.Restaurant;
import java.util.List;

/**
 *
 * @author fallen
 */
public class RestaurantCaseUseAdapter implements RestaurantCaseUseIntPort {
    
    private RestaurantGatewayIntPort restaurantGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;

    public RestaurantCaseUseAdapter(
            RestaurantGatewayIntPort restaurantGatewayIntPort, 
            ManageResultIntPort manageResultIntPort
    ) {
        this.restaurantGatewayIntPort = restaurantGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public Restaurant saveRestaurant(Restaurant restaurant) {
        Restaurant restaurantSaved = this.restaurantGatewayIntPort.saveRestaurant(restaurant);
        if (restaurantSaved == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("Error al guardar un restaurante");
        }
        
        return restaurantSaved;
    }

    @Override
    public Restaurant getRestaurant(int idRestaurant) {
        Restaurant restaurantFound = this.restaurantGatewayIntPort.getRestaurant(idRestaurant);
        if (restaurantFound == null) {
            this.manageResultIntPort.returnResultErrorNotFound("Error el restaurante no ha sido encontrado");
        }
        return restaurantFound;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> listRestaurants = this.restaurantGatewayIntPort.getAllRestaurant();
        if (listRestaurants == null || listRestaurants.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay restaurantes guardados");
        }
        return listRestaurants;
    }

    @Override
    public List<Restaurant> getRestaurantsByClient(int idClient) {
        List<Restaurant> listRestaurants = this.restaurantGatewayIntPort.getAllRestaurant();
        if (listRestaurants == null || listRestaurants.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay restaurantes guardados");
        }
        
        List<Restaurant> listRestaurantByClient = listRestaurants
                .stream()
                .filter(restaurant -> restaurant.getIdCliente() == idClient)
                .toList();
        
        if (listRestaurantByClient.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay restaurantes guardados");
        }
        
        return listRestaurantByClient;
    }

    @Override
    public List<Restaurant> getRestaurantByType(String typeCode) {
        List<Restaurant> listRestaurants = this.restaurantGatewayIntPort.getAllRestaurant();
        if (listRestaurants == null || listRestaurants.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay restaurantes guardados");
            return null;
        }
        
        List<Restaurant> listRestaurantByCode = listRestaurants
                .stream()
                .filter(restaurant -> restaurant.getCodigo().equals(typeCode))
                .toList();
        
        if (listRestaurantByCode == null || listRestaurantByCode.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay restaurantes guardados con el codigo " + typeCode);
            this.manageResultIntPort.mapperResultExceptionInLogger(this.getClass().getName(), new Exception("Error Restaurant not found " + typeCode));
            return null;
        }
        
        return listRestaurantByCode;
    }
}