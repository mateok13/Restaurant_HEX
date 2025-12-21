package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructDishSpecialMakeOrder.*;
import co.unicauca.hexagonal.domain.models.DishSpecial;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;

/**
 * Tabla de historial de pedidos de platos especiales
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableDishSpecialMakeOrder extends TableGenericBuilder<DishSpecial> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID", "NAME", "DESCRIPTION", "PRICE", " ");
    }

    @Override
    protected Object[] buildRow(DishSpecial item, int rowIndex) {
        Object[] row = new Object[5];
        
        JButton btnCartDishSpecial = new JButton("CarritoE");
        btnCartDishSpecial.setName("CarritoE");
        
        row[ID] = item.getIdDishSpecial();
        row[NAME] = item.getName();
        row[DESCRIPTION] = item.getDescription();
        row[PRICE] = item.getPrice();
        row[ADD_CARTSHOP_DISHSPECIAL_BUTTON] = btnCartDishSpecial;
        
        return row;
    }
}