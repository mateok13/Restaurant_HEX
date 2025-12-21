package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructDishSpecial.ID;
import co.unicauca.hexagonal.domain.models.DishSpecial;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;
import static co.unicauca.hexagonal.client.managetable.StructDishSpecial.NAME;
import static co.unicauca.hexagonal.client.managetable.StructDishSpecial.DESCRIPTION;
import static co.unicauca.hexagonal.client.managetable.StructDishSpecial.PRICE;
import static co.unicauca.hexagonal.client.managetable.StructDishSpecial.UPDATE_BUTTON;
import static co.unicauca.hexagonal.client.managetable.StructDishSpecial.DELETE_BUTTON;

/**
 * Tabla de platos especiales
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableDishSpecial extends TableGenericBuilder<DishSpecial> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID", "NAME", "DESCRIPTION", "PRICE", " ", " ");
    }

    @Override
    protected Object[] buildRow(DishSpecial item, int rowIndex) {
        Object[] row = new Object[6];
        
        JButton btnUpdate = new JButton("Modificar");
        btnUpdate.setName("Modificar");
        
        JButton btnDelete = new JButton("Eliminar");
        btnDelete.setName("Eliminar");
        
        row[ID] = item.getIdDishSpecial();
        row[NAME] = item.getName();
        row[DESCRIPTION] = item.getDescription();
        row[PRICE] = item.getPrice();
        row[UPDATE_BUTTON] = btnUpdate;
        row[DELETE_BUTTON] = btnDelete;
        
        return row;
    }
}