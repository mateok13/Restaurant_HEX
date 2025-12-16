package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.models.CartShop;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface CartCaseUseIntPort {
    public List<CartShop> getCartPortionDayByClientOrder(int idClient, int idOrder);
    public List<CartShop> getCartDishSpecialByClientOrder(int idClient, int idOrder);
}