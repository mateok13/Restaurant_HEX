package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.models.PortionOrder;
import co.unicauca.hexagonal.domain.models.StatusOrderEnum;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface OrderCaseUseIntPort {
    public Order saveOrder(Order order);
    public Order updateOrder(Order order, int idOrder);
    public boolean deleteOrder(int idOrder);
    public List<Order> getOrderByRestaurante(int idRestaurant);
    public List<Order> getHistoryOrder(int idClient, StatusOrderEnum statusOrder);
    public int getSumAllOrder(int idClient, int idOrder);
    public int getPriceDomicilieOrder(int idClient, int idOrder);
    public int getRestaurantTaxOrder(int idClient, int idOrder);
    public PortionOrder savePortionOrder(PortionOrder portionOrder);
    public PortionOrder updatePortionOrder(PortionOrder portionOrder, int idPortionOrder);
    public boolean deletePortionOrder(int idPortionOrder);
    public DishSpecialOrder saveDishSpecialOrder(DishSpecialOrder dishSpecialOrder);
    public DishSpecialOrder updateDishSpecialOrder(DishSpecialOrder dishSpecialOrder, int idDishSpecialOrder);
    public boolean deleteDishSpecialOrder(int idDishSpecialOrder);
}