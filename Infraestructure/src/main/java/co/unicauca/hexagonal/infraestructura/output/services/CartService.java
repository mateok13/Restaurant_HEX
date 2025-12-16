package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.CartShop;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import java.util.List;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class CartService extends ManageAccessSocket {

    public List<CartShop> getCartPortionDayByClientOrder(int idClient, int idOrder) {
        List<CartShop> listPortions = null;
        var orderRequest = new Order();
        orderRequest.setCliente(idClient);
        orderRequest.setIdPedido(idOrder);
        orderRequest.setTypeOrder("PortionDay");
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("cart");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        listPortions = convertJsonToDTo(responseJson, new TypeToken<List<CartShop>>(){}.getType());
        
        return listPortions;
    }


    public List<CartShop> getCartDishSpecialByClientOrder(int idClient, int idOrder) {
        List<CartShop> listDishSpecials = null;
        var orderRequest = new Order();
        orderRequest.setCliente(idClient);
        orderRequest.setIdPedido(idOrder);
        orderRequest.setTypeOrder("DishSpecial");
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("cart");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        listDishSpecials = convertJsonToDTo(responseJson, new TypeToken<List<CartShop>>(){}.getType());
        return listDishSpecials;
    }    
}