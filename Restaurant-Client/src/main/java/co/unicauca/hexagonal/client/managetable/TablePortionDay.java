package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructPortionDay.ID;
import co.unicauca.hexagonal.domain.models.PortionDay;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;
import static co.unicauca.hexagonal.client.managetable.StructPortionDay.NAME;
import static co.unicauca.hexagonal.client.managetable.StructPortionDay.DAY_OF_WEEK;
import static co.unicauca.hexagonal.client.managetable.StructPortionDay.CATEGORY;
import static co.unicauca.hexagonal.client.managetable.StructPortionDay.PRICE;
import static co.unicauca.hexagonal.client.managetable.StructPortionDay.UPDATE_BUTTON;
import static co.unicauca.hexagonal.client.managetable.StructPortionDay.DELETE_BUTTON;

/**
 * Tabla de raciones
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TablePortionDay extends TableGenericBuilder<PortionDay> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID", "NAME", "DAY OF WEEK", "CATEGORY", "PRICE", " ", " ");
    }

    @Override
    protected Object[] buildRow(PortionDay item, int rowIndex) {
        Object[] row = new Object[7];
        
        JButton btnUpdate = new JButton("Modificar");
        btnUpdate.setName("Modificar");
        
        JButton btnDelete = new JButton("Eliminar");
        btnDelete.setName("Eliminar");
        
        row[ID] = item.getIdPortionDay();
        row[NAME] = item.getName();
        row[DAY_OF_WEEK] = item.getIdMenuDay();
        row[CATEGORY] = item.getCategoryPortion();
        row[PRICE] = item.getPrice();
        row[UPDATE_BUTTON] = btnUpdate;
        row[DELETE_BUTTON] = btnDelete;
        
        return row;
    }
}