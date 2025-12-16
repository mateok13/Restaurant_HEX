package co.unicauca.hexagonal.infraestructure.input.common;

import co.unicauca.hexagonal.domain.repositorys.ICartRepository;
import co.unicauca.hexagonal.domain.repositorys.IClientRepository;
import co.unicauca.hexagonal.domain.repositorys.IDishSpecialRepository;
import co.unicauca.hexagonal.domain.repositorys.IMenuRepository;
import co.unicauca.hexagonal.domain.repositorys.IOrderRepository;
import co.unicauca.hexagonal.domain.repositorys.IPortionRepository;
import co.unicauca.hexagonal.domain.repositorys.IResourceRepository;
import co.unicauca.hexagonal.domain.repositorys.IRestaurantRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.CartRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.ClientRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.DishSpecialRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.MenuRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.OrderRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.PortionRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.ResourceRepository;
import co.unicauca.hexagonal.infraestructure.output.repositorys.RestaurantRepository;

/**
 *
 * @author fallen
 */
public class FactoryRepository {
    
    private static FactoryRepository instance;
    
    private FactoryRepository() {}
    
    public static FactoryRepository getInstance() {
        if(instance == null) {
            instance = new FactoryRepository();
        }
        
        return instance;
    }
    
    
    public ICartRepository getCartRepository() {
        return new CartRepository();
    }
    
    public IClientRepository getClientRepository() {
        return new ClientRepository();
    }
    
    public IDishSpecialRepository getDishSpecialRepository() {
        return new DishSpecialRepository();
    }
    
    public IMenuRepository getMenuRepository() {
        return new MenuRepository();
    }
    
    public IOrderRepository getOrderRepository() {
        return new OrderRepository();
    }
    
    public IPortionRepository getPortionRepository() {
        return new PortionRepository();
    }
    
    public IResourceRepository getResourceRepository() {
        return new ResourceRepository();
    }
    
    public IRestaurantRepository getRestaurantRepository() {
        return new RestaurantRepository();
    }
}