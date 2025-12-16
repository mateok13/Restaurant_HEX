package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.application.input.CartCaseUseIntPort;
import co.unicauca.hexagonal.domain.caseuses.CartCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.CartShop;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.repositorys.ICartRepository;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.CartGatewayImplAdapter;
import com.google.gson.reflect.TypeToken;
import java.awt.Component;
import java.util.List;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class CartServiceServer implements IProcessService {
    
    private final CartCaseUseIntPort cartCaseUseIntPort;

    public CartServiceServer() {
        ICartRepository cartRepository = FactoryRepository.getInstance().getCartRepository();
        var cartGateway = new CartGatewayImplAdapter(cartRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.cartCaseUseIntPort = new CartCaseUseAdapter(cartGateway, manageResultIntPort);
    }

    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("cart");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<Order>) convertJsonToDTo(requestJson, new TypeToken<Protocol<Order>>(){}.getType());
        System.out.println("Process request before called service " + requestJson);
        
        List<CartShop> responseDto = null;
        if (requestDto.getAction().equals("GET") && requestDto.getPayload().getTypeOrder().equals("DishSpecial")) {
            responseDto = this.cartCaseUseIntPort.getCartDishSpecialByClientOrder(requestDto.getPayload().getCliente(), requestDto.getPayload().getIdPedido());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getTypeOrder().equals("PortionDay")) {
            responseDto = this.cartCaseUseIntPort.getCartPortionDayByClientOrder(requestDto.getPayload().getCliente(), requestDto.getPayload().getIdPedido());
        }
        
        var responseJson = responseDto != null 
                ? convertDtoToJson(responseDto)
                : null;
        
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}