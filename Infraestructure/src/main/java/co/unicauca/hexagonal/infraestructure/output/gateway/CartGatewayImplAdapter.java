package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.CartGatewayIntPort;
import co.unicauca.hexagonal.domain.models.CartShop;
import co.unicauca.hexagonal.domain.repositorys.ICartRepository;
import java.util.List;

/**
 *
 * @author fallen
 */
public class CartGatewayImplAdapter implements CartGatewayIntPort {
    
    private ICartRepository cartRepository;

    public CartGatewayImplAdapter(ICartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public List<CartShop> getCartPortionDayByClientOrder(int idClient, int idOrder) {
        return this.cartRepository.getCartPortionDayByClientOrder(idClient, idOrder);
    }

    @Override
    public List<CartShop> getCartDishSpecialByClientOrder(int idClient, int idOrder) {
        return this.cartRepository.getCartDishSpecialByClientOrder(idClient, idOrder);
    }
}