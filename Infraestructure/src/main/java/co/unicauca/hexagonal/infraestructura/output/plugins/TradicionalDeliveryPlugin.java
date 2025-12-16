package co.unicauca.hexagonal.infraestructura.output.plugins;

import co.unicauca.hexagonal.domain.models.Delivery;
import co.unicauca.hexagonal.domain.plugins.IDeliveryPlugin;

/**
 *
 * @author fallen
 */
public class TradicionalDeliveryPlugin implements IDeliveryPlugin {

    @Override
    public int getCostDomicilie(Delivery delivery) {
        double distancia = delivery.getDistance();

        int cost;
        
        cost = (int)(distancia * 50);
        
        return cost;
    }

    @Override
    public int getRestaurantTax(Delivery delivery) {
        double sumaOrder = delivery.getPrecio();
        
        int cost;
        
        cost = (int)(sumaOrder + (sumaOrder * 0.11));    

        return cost;
    }
}