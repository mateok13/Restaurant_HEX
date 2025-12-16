package co.unicauca.hexagonal.infraestructura.input.services;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author fallen
 */
public class FactoryServiceServer {
    private static FactoryServiceServer instance;

    private FactoryServiceServer() {}
    
    public static FactoryServiceServer getInstance() {
        if (instance == null) {
            instance = new FactoryServiceServer();
        }
        return instance;
    }
    
    public List<IProcessService> getServices() {
        var services = new ArrayList<IProcessService>();
        services.add(new CartServiceServer());
        services.add(new ClientServiceServer());
        services.add(new DishSpecialServiceServer());
        services.add(new MenuServiceServer());
        services.add(new OrderServiceServer());
        services.add(new PortionServiceServer());
        services.add(new ResourceServiceServer());
        services.add(new RestaurantServiceServer());
        services.add(new PortionOrderServiceServer());
        services.add(new DishSpecialOrderServiceServer());
        return services;
    }
}