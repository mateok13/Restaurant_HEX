package co.unicauca.hexagonal.application.output;

import co.unicauca.hexagonal.domain.models.Restaurant;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface RestaurantGatewayIntPort {
    public Restaurant saveRestaurant(Restaurant restaurant);
    public Restaurant getRestaurant(int idRestaurant);
    public List<Restaurant> getAllRestaurant();
}