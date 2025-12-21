package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.models.PortionOrder;
import co.unicauca.hexagonal.domain.models.StatusOrderEnum;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class OrderService extends ManageAccessSocket {

    public Order saveOrder(Order order) {
        Order orderSaved = null;
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(order);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        orderSaved = convertJsonToDTo(responseJson, Order.class);
        
        return orderSaved;
    }

    public Order updateOrder(Order order, int idOrder, StatusOrderEnum statusOrder) {
        Order orderUpdateStatus = null;
        
        order.setIdOrder(idOrder);
        order.setStatusOrder(statusOrder);
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(order);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        orderUpdateStatus = convertJsonToDTo(responseJson, Order.class);
        
        return orderUpdateStatus;
    }

    public boolean deleteOrder(int idOrder) {
        boolean isDeleteOrder = false;
        
        var orderRequest = new Order();
        orderRequest.setIdOrder(idOrder);
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("DELETE");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        isDeleteOrder = convertJsonToDTo(responseJson, new TypeToken<List<Order>>(){}.getType()) == null 
                ? isDeleteOrder
                : true;
        
        return isDeleteOrder;
    }

    public List<Order> getOrderByRestaurante(int idRestaurant) {
        List<Order> listOrderRestaurants = null;
        
        var orderRequest = new Order();
        orderRequest.setIdRestaurant(idRestaurant);
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        listOrderRestaurants = convertJsonToDTo(responseJson, new TypeToken<List<Order>>(){}.getType());
        
        return listOrderRestaurants;
    }

    public List<Order> getHistoryOrder(int idClient, StatusOrderEnum status) {
        List<Order> listOrderClientHistory = null;
        
        var orderRequest = new Order();
        orderRequest.setIdClient(idClient);
        orderRequest.setStatusOrder(status);
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        listOrderClientHistory = convertJsonToDTo(responseJson, new TypeToken<List<Order>>(){}.getType());
        
        return listOrderClientHistory;
    }
    
    public int getSumAllOrder(int idClient, int idOrder) {
        int priceDomicilie = 0;
        
        var orderRequest = new Order();
        orderRequest.setIdClient(idClient);
        orderRequest.setIdOrder(idOrder);
        orderRequest.setTypeOrder("sumAllOrder");
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        priceDomicilie = convertJsonToDTo(responseJson, Integer.class);
        
        return priceDomicilie;
    }

    public int getPriceDomicilieOrder(int idClient, int idOrder) {
        int priceDomicilie = 0;
        
        var orderRequest = new Order();
        orderRequest.setIdClient(idClient);
        orderRequest.setIdOrder(idOrder);
        orderRequest.setTypeOrder("priceDomicilieOrder");
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        priceDomicilie = convertJsonToDTo(responseJson, Integer.class);
        
        return priceDomicilie;
    }

    public int getRestaurantTaxOrder(int idClient, int idOrder) {
        int priceTaxRestaurant = 0;
        
        var orderRequest = new Order();
        orderRequest.setIdClient(idClient);
        orderRequest.setIdOrder(idOrder);
        orderRequest.setTypeOrder("restaurantTaxOrder");
        
        var protocolRequest = new Protocol<Order>();
        protocolRequest.setAction("GET");
        protocolRequest.setResource("order");
        protocolRequest.setPayload(orderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<Order>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        priceTaxRestaurant = convertJsonToDTo(responseJson, Integer.class);
        
        return priceTaxRestaurant;
    }

    public PortionOrder savePortionOrder(PortionOrder portionOrder) {
        PortionOrder portionOrderResponse = null;
        var protocolRequest = new Protocol<PortionOrder>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("portionOrder");
        protocolRequest.setPayload(portionOrder);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<PortionOrder>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        portionOrderResponse = convertJsonToDTo(responseJson, PortionOrder.class);
        
        return portionOrderResponse;
    }

    public PortionOrder updatePortionOrder(PortionOrder portionOrder, int idPortionOrder) {
        PortionOrder portionOrderResponse = null;
        portionOrder.setIdPortionDayOrder(idPortionOrder);
        var protocolRequest = new Protocol<PortionOrder>();
        protocolRequest.setAction("PUT");
        protocolRequest.setResource("portionOrder");
        protocolRequest.setPayload(portionOrder);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<PortionOrder>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        portionOrderResponse = convertJsonToDTo(responseJson, PortionOrder.class);
        
        return portionOrderResponse;
    }

    public boolean deletePortionOrder(int idPortionOrder) {
        PortionOrder portionOrderResponse = null;
        
        var portionOrderRequest = new PortionOrder();
        portionOrderRequest.setIdPortionDayOrder(idPortionOrder);
        
        var protocolRequest = new Protocol<PortionOrder>();
        protocolRequest.setAction("DELETE");
        protocolRequest.setResource("portionOrder");
        protocolRequest.setPayload(portionOrderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<PortionOrder>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        portionOrderResponse = convertJsonToDTo(responseJson, PortionOrder.class);
        
        return portionOrderResponse != null;
    }

    public DishSpecialOrder saveDishSpecialOrder(DishSpecialOrder dishSpecialOrder) {
        DishSpecialOrder dishSpecialOrderResponse = null;
        var protocolRequest = new Protocol<DishSpecialOrder>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("dishSpecialOrder");
        protocolRequest.setPayload(dishSpecialOrder);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<DishSpecialOrder>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        dishSpecialOrderResponse = convertJsonToDTo(responseJson, DishSpecialOrder.class);
        
        return dishSpecialOrderResponse;
    }

    public DishSpecialOrder updateDishSpecialOrder(DishSpecialOrder dishSpecialOrder, int idDishSpecialOrder) {
        DishSpecialOrder dishSpecialOrderResponse = null;
        dishSpecialOrder.setIdDishSpecialOrder(idDishSpecialOrder);
        var protocolRequest = new Protocol<DishSpecialOrder>();
        protocolRequest.setAction("PUT");
        protocolRequest.setResource("dishSpecialOrder");
        protocolRequest.setPayload(dishSpecialOrder);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<DishSpecialOrder>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        dishSpecialOrderResponse = convertJsonToDTo(responseJson, DishSpecialOrder.class);
        
        return dishSpecialOrderResponse;
    }

    public boolean deleteDishSpecialOrder(int idDishSpecialOrder) {
        DishSpecialOrder dishSpecialOrderResponse = null;
        
        var dishSpecialOrderRequest = new DishSpecialOrder();
        dishSpecialOrderRequest.setIdDishSpecialOrder(idDishSpecialOrder);
        
        var protocolRequest = new Protocol<DishSpecialOrder>();
        protocolRequest.setAction("DELETE");
        protocolRequest.setResource("dishSpecialOrder");
        protocolRequest.setPayload(dishSpecialOrderRequest);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<DishSpecialOrder>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        dishSpecialOrderResponse = convertJsonToDTo(responseJson, DishSpecialOrder.class);
        
        return dishSpecialOrderResponse != null;
    }
}