package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.OrderGatewayIntPort;
import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.models.PortionOrder;
import co.unicauca.hexagonal.domain.models.StatusOrderEnum;
import co.unicauca.hexagonal.domain.plugins.IDeliveryPlugin;
import co.unicauca.hexagonal.domain.repositorys.IOrderRepository;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryPlugin;
import java.util.List;

/**
 *
 * @author fallen
 */
public class OrderGatewayImplAdapter implements OrderGatewayIntPort {
    
    private IOrderRepository orderRepository;

    public OrderGatewayImplAdapter(IOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order saveOrder(Order order) {
        return this.orderRepository.addOrder(order);
    }

    @Override
    public Order updateOrder(Order order, int idOrder) {
        return this.orderRepository.updateOrder(order, idOrder);
    }

    @Override
    public boolean deleteOrder(int idOrder) {
        return this.orderRepository.deleteOrder(idOrder);
    }

    @Override
    public List<Order> getOrderByRestaurante(int idRestaurant) {
        return this.orderRepository.getListOrder(idRestaurant);
    }

    @Override
    public List<Order> getOrderHistory(int idRestaurant, StatusOrderEnum status) {
        return this.orderRepository.getListHistoryOrder(idRestaurant, status);
    }

    @Override
    public List<Order> getOrderAll() {
        return this.orderRepository.getOrderAll();
    }
    
    @Override
    public int getSumAllOrder(int idClient, int idOrder) {
        return this.orderRepository.getSumAllOrder(idClient, idOrder);
    }

    @Override
    public int getPriceDomicilieOrder(int idClient, int idOrder) {
        var delivery = this.orderRepository.getPriceDomicileOrder(idClient, idOrder);
        if (delivery == null)
            return 0;
        
        var plugin = this.getPluginByRestaurant(delivery.getRestaurantCode());
        return plugin.getCostDomicilie(delivery);
    }

    @Override
    public int getRestauranteTaxOrder(int idClient, int idOrder) {
        var delivery = this.orderRepository.getRestaurantTax(idClient, idOrder);
        if (delivery == null) 
            return 0;
        
        var plugin = this.getPluginByRestaurant(delivery.getRestaurantCode());
        return plugin.getRestaurantTax(delivery);
    }

    @Override
    public PortionOrder savePortionOrder(PortionOrder portionOrder) {
        return this.orderRepository.addPortionOrder(portionOrder);
    }

    @Override
    public PortionOrder updatePortionOrder(PortionOrder portionOrder, int idPortionOrder) {
        return this.orderRepository.updatePortionOrder(portionOrder, idPortionOrder);
    }

    @Override
    public boolean deletePortionOrder(int idPortionOrder) {
        return this.orderRepository.deletePortionOrder(idPortionOrder);
    }

    @Override
    public DishSpecialOrder saveDishSpecialOrder(DishSpecialOrder dishSpecialOrder) {
        return this.orderRepository.addDishSpecialOrder(dishSpecialOrder);
    }

    @Override
    public DishSpecialOrder updateDishSpecialOrder(DishSpecialOrder dishSpecialOrder, int idDishSpecialOrder) {
        return this.orderRepository.updateDishSpecialOrder(dishSpecialOrder, idDishSpecialOrder);
    }

    @Override
    public boolean deleteDishSpecialOrder(int idDishSpecialOrder) {
        return this.orderRepository.deleteDishSpecialOrder(idDishSpecialOrder);
    }
    
    private IDeliveryPlugin getPluginByRestaurant(String codeRestaurant) {
        return FactoryPlugin.getInstance().getPluginRestaurant(codeRestaurant);
    }
}