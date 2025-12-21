package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructCartShop.*;
import co.unicauca.hexagonal.domain.models.CartShop;
import java.util.Arrays;
import java.util.List;
import javax.swing.JButton;

/**
 * Tabla del carrito para porciones/platos especiales
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableCartShop extends TableGenericBuilder<CartShop> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID", "NAME", "PRICE", "QUANTITY", " ", " ", " ");
    }

    @Override
    protected Object[] buildRow(CartShop item, int rowIndex) {
        Object[] row = new Object[7];
        
        JButton btnIncrease = new JButton("Aumentar");
        btnIncrease.setName("Aumentar");
        
        JButton btnDecrease = new JButton("Disminuir");
        btnDecrease.setName("Disminuir");
        
        JButton btnDelete = new JButton("Eliminar");
        btnDelete.setName("Eliminar");
        
        row[ID] = item.getIdCartShop();
        row[NAME] = item.getName();
        row[PRICE] = item.getPrice();
        row[QUANTITY] = item.getQuantity();
        row[INCREASE_BUTTON] = btnIncrease;
        row[DECREASE_BUTTON] = btnDecrease;
        row[DELETE_BUTTON] = btnDelete;
        
        return row;
    }
}