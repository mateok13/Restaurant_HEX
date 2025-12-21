package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructHistoryOrder.*;
import co.unicauca.hexagonal.domain.models.Order;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;

/**
 * Tabla de historial de pedidos
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableHistoryOrder extends TableGenericBuilder<Order> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID ORDER", "NAME", "DATE CREATED", "DATE PAYED", " ");
    }

    @Override
    protected Object[] buildRow(Order item, int rowIndex) {
        Object[] row = new Object[5];
        
        JButton btnView = new JButton("Visualizar");
        btnView.setName("Visualizar");
        
        row[ID] = item.getIdOrder();
        row[NAME] = item.getStatusOrder();
        row[DATE_CREATED] = item.getDateCreated();
        row[DATE_PAYED] = item.getDatePayed();
        row[VIEWORDER_BUTTON] = btnView;
        
        return row;
    }
}