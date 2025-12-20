package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.caseuses.CartCaseUseIntPort;
import co.unicauca.hexagonal.application.output.CartGatewayIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import co.unicauca.hexagonal.domain.models.CartShop;
import java.util.List;

/**
 *
 * @author fallen
 */
public class CartCaseUseAdapter implements CartCaseUseIntPort {
    
    private CartGatewayIntPort cartGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;

    public CartCaseUseAdapter(
            CartGatewayIntPort cartGatewayIntPort, 
            ManageResultIntPort manageResultIntPort
    ) {
        this.cartGatewayIntPort = cartGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public List<CartShop> getCartPortionDayByClientOrder(int idClient, int idOrder) {
        List<CartShop> cartshop = this.cartGatewayIntPort.getCartPortionDayByClientOrder(idClient, idOrder);
        
        if(cartshop == null || cartshop.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay lista de pedidos por porcion para la orden");
        }
        
        return cartshop;
    }

    @Override
    public List<CartShop> getCartDishSpecialByClientOrder(int idClient, int idOrder) {
        List<CartShop> cartshop = this.cartGatewayIntPort.getCartDishSpecialByClientOrder(idClient, idOrder);
        
        if(cartshop == null || cartshop.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay lista de pedidos por plato especial para la orden");
        }
        
        return cartshop;
    }
}