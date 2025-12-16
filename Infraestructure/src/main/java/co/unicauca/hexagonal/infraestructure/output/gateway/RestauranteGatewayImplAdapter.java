package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.RestaurantGatewayIntPort;
import co.unicauca.hexagonal.domain.models.Restaurant;
import co.unicauca.hexagonal.domain.repositorys.IRestaurantRepository;
import java.util.List;

/**
 *
 * @author fallen
 */
public class RestauranteGatewayImplAdapter implements RestaurantGatewayIntPort {
    
    private IRestaurantRepository restaurantRepository;

    public RestauranteGatewayImplAdapter(IRestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Override
    public Restaurant saveRestaurant(Restaurant restaurant) {
        return this.restaurantRepository.saveRestaurant(restaurant);
    }

    @Override
    public Restaurant getRestaurant(int idRestaurant) {
        return this.restaurantRepository.getRestaurant(idRestaurant);
    }

    @Override
    public List<Restaurant> getAllRestaurant() {
        return this.restaurantRepository.getAllRestaurant();
    }
}