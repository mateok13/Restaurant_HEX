package co.unicauca.hexagonal.client.access;

import co.unicauca.hexagonal.infraestructura.output.services.CartService;
import co.unicauca.hexagonal.infraestructura.output.services.ClientService;
import co.unicauca.hexagonal.infraestructura.output.services.DishSpecialService;
import co.unicauca.hexagonal.infraestructura.output.services.MenuService;
import co.unicauca.hexagonal.infraestructura.output.services.OrderService;
import co.unicauca.hexagonal.infraestructura.output.services.PortionService;
import co.unicauca.hexagonal.infraestructura.output.services.ResourceService;
import co.unicauca.hexagonal.infraestructura.output.services.RestaurantService;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;

/**
 * Fabrica que retorna una instancia para el acceso al servidor
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class Factory {
    private static Factory instance;
    
    private Factory() {}
    
    public static Factory getInstance(){
        if(instance == null) {
            instance = new Factory();
        }
        return instance;
    }
    
    /**
     * crea una clase concreta de ManageAccessSocket que realiza la comunicacion
     * @return 
     */
    public ManageAccessSocket getService(String type) {
        ManageAccessSocket result = null;
        switch (type){
            case "cart":
                result = new CartService();
                break;
            case "client":
                result = new ClientService();
                break;
            case "dishSpecial":
                result = new DishSpecialService();
                break;
            case "menu":
                result = new MenuService();
                break;
            case "order":
                result = new OrderService();
                break;
            case "portion":
                result = new PortionService();
                break;
            case "resource":
                result = new ResourceService();
                break;
            case "restaurant":
                result = new RestaurantService();
                break;
        }
        return result;
    }
}