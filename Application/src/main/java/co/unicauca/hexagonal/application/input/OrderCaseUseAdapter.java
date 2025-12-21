package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.caseuses.OrderCaseUseIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import co.unicauca.hexagonal.application.output.OrderGatewayIntPort;
import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.models.PortionOrder;
import co.unicauca.hexagonal.domain.models.StatusOrderEnum;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author fallen
 */
public class OrderCaseUseAdapter implements OrderCaseUseIntPort {
    
    private OrderGatewayIntPort orderGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;

    public OrderCaseUseAdapter(
            OrderGatewayIntPort orderGatewayIntPort, 
            ManageResultIntPort manageResultIntPort
    ) {
        this.orderGatewayIntPort = orderGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public Order saveOrder(Order order) {
        Order orderSaved = this.orderGatewayIntPort.saveOrder(order);
        if (orderSaved == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo guardar la orden, vuelva a intentarlo");
        }
        return orderSaved;
    }

    @Override
    public Order updateOrder(Order order, int idOrder) {
        if (order.getStatusOrder() == StatusOrderEnum.PAGADO && order.getDatePayed() == null) {
            order.setDatePayed(LocalDateTime.now());
        }
        Order orderUpdate = this.orderGatewayIntPort.updateOrder(order, idOrder);
        if (orderUpdate == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo actualizar el estado de la order, vuelva a intentarlo");
        }
        return orderUpdate;
    }

    @Override
    public boolean deleteOrder(int idOrder) {
        boolean isOrderDelete = this.orderGatewayIntPort.deleteOrder(idOrder);
        if (!isOrderDelete) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo eliminar la order, vuelva a intentarlo");
        }
        return isOrderDelete;
    }

    @Override
    public List<Order> getOrderByRestaurante(int idRestaurant) {
        List<Order> orderByRestaurantList = this.orderGatewayIntPort.getOrderByRestaurante(idRestaurant);
        if (orderByRestaurantList == null || orderByRestaurantList.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay ordenes para el restaurante seleccionado");
        }
        return orderByRestaurantList;
    }

    @Override
    public List<Order> getHistoryOrder(int idClient, StatusOrderEnum statusOrder) {
        List<Order> orderHistoryList = this.orderGatewayIntPort.getOrderAll();
        if (orderHistoryList == null || orderHistoryList.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay historia de ordenes activo");
        }
        List<Order> orderHistoryFilteredByClient = orderHistoryList
                .stream()
                .filter(order -> order.getIdClient() == idClient && order.getStatusOrder() == statusOrder)
                .toList();
        
        if (orderHistoryFilteredByClient.isEmpty()) {
            this.manageResultIntPort.returnResultErrorNotFound("No se encontro ordenes activa para el cliente " 
                    + idClient + " con estado " + statusOrder);
        }
        
        return orderHistoryFilteredByClient;
    }
    
    @Override
    public int getSumAllOrder(int idClient, int idOrder) {
        return this.orderGatewayIntPort.getSumAllOrder(idClient, idOrder);
    }

    @Override
    public int getPriceDomicilieOrder(int idClient, int idOrder) {
        return this.orderGatewayIntPort.getPriceDomicilieOrder(idClient, idOrder);
    }

    @Override
    public int getRestaurantTaxOrder(int idClient, int idOrder) {
        return this.orderGatewayIntPort.getRestauranteTaxOrder(idClient, idOrder);
    }

    @Override
    public PortionOrder savePortionOrder(PortionOrder portionOrder) {
        PortionOrder portionOrderAdded = this.orderGatewayIntPort.savePortionOrder(portionOrder);
        
        if (portionOrderAdded == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se agrego una racion a su pedido");
        }
        
        return portionOrderAdded;
    }

    @Override
    public PortionOrder updatePortionOrder(PortionOrder portionOrder, int idPortionOrder) {
        PortionOrder portionOrderUpdated = this.orderGatewayIntPort.updatePortionOrder(portionOrder, idPortionOrder);
        
        if (portionOrderUpdated == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo actualizar una racion de su pedido");
        }
        
        return portionOrderUpdated;
    }

    @Override
    public boolean deletePortionOrder(int idPortionOrder) {
        boolean isDeletePortionOrder = this.orderGatewayIntPort.deletePortionOrder(idPortionOrder);
        
        if (!isDeletePortionOrder) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo eliminar una racion de su pedido");
        }
        
        return isDeletePortionOrder;
    }

    @Override
    public DishSpecialOrder saveDishSpecialOrder(DishSpecialOrder dishSpecialOrder) {
        DishSpecialOrder dishSpecialOrderAdded = this.orderGatewayIntPort.saveDishSpecialOrder(dishSpecialOrder);
        
        if (dishSpecialOrderAdded == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo agregar un plato especial a su pedido");
        }
        
        return dishSpecialOrderAdded;
    }

    @Override
    public DishSpecialOrder updateDishSpecialOrder(DishSpecialOrder dishSpecialOrder, int idDishSpecialOrder) {
        DishSpecialOrder dishSpecialOrderUpdated = this.orderGatewayIntPort.updateDishSpecialOrder(dishSpecialOrder, idDishSpecialOrder);
        
        if (dishSpecialOrderUpdated == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo actualizar un plato especial de su pedido");
        }
        
        return dishSpecialOrderUpdated;
    }

    @Override
    public boolean deleteDishSpecialOrder(int idDishSpecialOrder) {
        boolean isDeleteDishSpecialOrder = this.orderGatewayIntPort.deleteDishSpecialOrder(idDishSpecialOrder);
        
        if (!isDeleteDishSpecialOrder) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo eliminar un plato especial de su pedido");
        }
        
        return isDeleteDishSpecialOrder;
    }
}