package co.unicauca.hexagonal.infraestructure.input.common;

import co.unicauca.hexagonal.domain.plugins.IDeliveryPlugin;
import co.unicauca.hexagonal.infraestructura.output.plugins.MexicanoDeliveryPlugin;
import co.unicauca.hexagonal.infraestructura.output.plugins.OrientalDeliveryPlugin;
import co.unicauca.hexagonal.infraestructura.output.plugins.TradicionalDeliveryPlugin;

/**
 *
 * @author fallen
 */
public class FactoryPlugin {
    private static FactoryPlugin instance;
    
    private FactoryPlugin() {}
    
    public static FactoryPlugin getInstance() {
        if (instance == null) {
            instance = new FactoryPlugin();
        }
        return instance;
    }
    
    public IDeliveryPlugin getPluginRestaurant(String codeRestaurant) {
        IDeliveryPlugin plugin = null;
        switch (codeRestaurant) {
            case "mx":
                plugin = new MexicanoDeliveryPlugin();
            case "tr":
                plugin = new TradicionalDeliveryPlugin();
            case "or":
                plugin = new OrientalDeliveryPlugin();
        }
        return plugin;
    }
}