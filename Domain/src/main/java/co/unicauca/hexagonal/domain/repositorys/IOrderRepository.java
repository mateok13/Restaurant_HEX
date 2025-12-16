package co.unicauca.hexagonal.domain.repositorys;

import co.unicauca.hexagonal.domain.models.Delivery;
import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.models.PortionOrder;
import co.unicauca.hexagonal.domain.models.StatusOrderEnum;
import java.util.List;

/**
 *
 * @author fallen
 */
public interface IOrderRepository {
    
    /**
     * agrega un pedido
     * @param pedido informacion a registrar
     * @return 
     */
    public Order addOrder(Order order);
    
    public Order updateOrder(Order order, int orderId);
    
    /**
     * lista los pedidos
     * @param idRestaurante restaurante asociado, identificador
     * @return 
     */
    public List<Order> getListOrder(int idRestaurant);
    
    public List<Order> getOrderAll();
    
    public List<Order> getListHistoryOrder(int idClient, StatusOrderEnum status);
    
    public boolean deleteOrder(int idOrder);
    
    public int getSumAllOrder(int idClient, int idOrder);
    
    public Delivery getPriceDomicileOrder(int idClient, int idOrder);
    
    /**
     * TODO: Change method place
     * @param idCliente
     * @param idPedido
     * @return 
     */
    public Delivery getRestaurantTax(int idClient, int idOrder); 
    
    /**
     * agrega un pedido de racion 
     * @param racionPed informacion a registrar
     * @return 
     */
    public PortionOrder addPortionOrder(PortionOrder portionOrder);
    
    public PortionOrder updatePortionOrder(PortionOrder portionOrder, int idPortionOrder);
    
    public boolean deletePortionOrder(int idPortionOrder);
    
    /**
     * agrega un pedido de platos especiales
     * @param platoEspecialPed informacion a registrar
     * @return 
     */
    public DishSpecialOrder addDishSpecialOrder(DishSpecialOrder dishSpecialOrder);
    
    public DishSpecialOrder updateDishSpecialOrder(DishSpecialOrder dishSpecialOrder, int idDishSpecialOrder);
    
    public boolean deleteDishSpecialOrder(int idDishSpecialOrder);
}