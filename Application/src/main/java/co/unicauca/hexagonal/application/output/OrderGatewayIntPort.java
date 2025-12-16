package co.unicauca.hexagonal.application.output;

import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.models.PortionOrder;
import co.unicauca.hexagonal.domain.models.StatusOrderEnum;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface OrderGatewayIntPort {
    public Order saveOrder(Order order);
    public Order updateOrder(Order order, int idOrder);
    public boolean deleteOrder(int idOrder);
    public List<Order> getOrderByRestaurante(int idRestaurant);
    public List<Order> getOrderHistory(int idRestaurant, StatusOrderEnum status);
    public List<Order> getOrderAll();
    public int getSumAllOrder(int idClient, int idOrder);
    public int getPriceDomicilieOrder(int idClient, int idOrder);
    public int getRestauranteTaxOrder(int idClient, int idOrder);
    public PortionOrder savePortionOrder(PortionOrder portionOrder);
    public PortionOrder updatePortionOrder(PortionOrder portionOrder, int idPortionOrder);
    public boolean deletePortionOrder(int idPortionOrder);
    public DishSpecialOrder saveDishSpecialOrder(DishSpecialOrder dishSpecialOrder);
    public DishSpecialOrder updateDishSpecialOrder(DishSpecialOrder dishSpecialOrder, int idDishSpecialOrder);
    public boolean deleteDishSpecialOrder(int idDishSpecialOrder);
}