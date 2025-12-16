package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.models.Restaurant;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface RestaurantCaseUseIntPort {
    public Restaurant saveRestaurant(Restaurant restaurant);
    public Restaurant getRestaurant(int idRestaurant);
    public List<Restaurant> getAllRestaurants();
    public List<Restaurant> getRestaurantsByClient(int idClient);
    public List<Restaurant> getRestaurantByType(String typeCode);
}