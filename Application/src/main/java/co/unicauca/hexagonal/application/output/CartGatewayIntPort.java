package co.unicauca.hexagonal.application.output;

import co.unicauca.hexagonal.domain.models.CartShop;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface CartGatewayIntPort {
    public List<CartShop> getCartPortionDayByClientOrder(int idClient, int idOrder);
    public List<CartShop> getCartDishSpecialByClientOrder(int idClient, int idOrder);
}