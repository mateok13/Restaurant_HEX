package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructOrder.*;
import co.unicauca.hexagonal.domain.models.Order;
import java.util.Arrays;
import java.util.List;

/**
 * Tabla de pedidos
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableOrder extends TableGenericBuilder<Order> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID ORDER", "ID CLIENT", "ID RESTAURANT", "STATUS ORDER", "DATE CREATED");
    }

    @Override
    protected Object[] buildRow(Order item, int rowIndex) {
        Object[] row = new Object[5];
        
        row[ID_ORDER] = item.getIdOrder();
        row[ID_CLIENT] = item.getIdClient();
        row[ID_RESTAURANT] = item.getIdRestaurant();
        row[STATUS_ORDER] = item.getStatusOrder();
        row[DATE_CREATED] = item.getDateCreated();
        
        return row;
    }
}