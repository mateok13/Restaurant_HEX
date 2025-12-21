package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructRestaurantMakeOrder.*;
import co.unicauca.hexagonal.domain.models.Restaurant;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;

/**
 * Tabla de los restaurantes donde se hicieron el pedido
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableRestaurantMakeOrder extends TableGenericBuilder<Restaurant> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID", "NAME", "RACE", "STREET", " ");
    }

    @Override
    protected Object[] buildRow(Restaurant item, int rowIndex) {
        Object[] row = new Object[5];
        
        JButton btnOrder = new JButton("Pedir");
        btnOrder.setName("Pedir");
        
        row[ID] = item.getIdRestaurant();
        row[NAME] = item.getName();
        row[STREET] = item.getRace();
        row[RACE] = item.getStreet();
        row[ORDER_BUTTON] = btnOrder;
        
        return row;
    }
}