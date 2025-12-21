package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructPortionDayMakeOrder.*;
import co.unicauca.hexagonal.domain.models.PortionDay;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;

/**
 * Tabla de historial de pedidos de raciones
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TablePortionDayMakeOrder extends TableGenericBuilder<PortionDay> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID", "NAME", "DAY OF WEEK", "CATEGORY", "PRICE", " ");
    }

    @Override
    protected Object[] buildRow(PortionDay item, int rowIndex) {
        Object[] row = new Object[6];
        
        JButton btnCartPortionDay = new JButton("CarritoR");
        btnCartPortionDay.setName("CarritoR");
        
        row[ID] = item.getIdPortionDay();
        row[NAME] = item.getName();
        row[DAY_OF_WEEK] = item.getIdMenuDay();
        row[CATEGORY] = item.getCategoryPortion();
        row[PRICE] = item.getPrice();
        row[ADD_CARTSHOP_PORTIONDAY_BUTTON] = btnCartPortionDay;
        
        return row;
    }
}