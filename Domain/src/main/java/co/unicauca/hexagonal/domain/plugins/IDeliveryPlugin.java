package co.unicauca.hexagonal.domain.plugins;

import co.unicauca.hexagonal.domain.models.Delivery;

/**
 *
 * @author fallen
 */
public interface IDeliveryPlugin {
    
    int getCostDomicilie(Delivery delivery);
    
    int getRestaurantTax(Delivery delivery);
}