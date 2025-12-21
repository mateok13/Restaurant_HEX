package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructCartShopConfirm.*;
import co.unicauca.hexagonal.domain.models.CartShop;
import java.util.Arrays;
import java.util.List;

/**
 * Tabla de carrito de raciones/platos especiales a confirmar
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableCartShopConfirm extends TableGenericBuilder<CartShop> {

    @Override
    protected List<String> getColumnNames() {
        return Arrays.asList("ID", "NAME", "PRICE", "QUANTITY");
    }

    @Override
    protected Object[] buildRow(CartShop item, int rowIndex) {
        Object[] row = new Object[4];
        
        row[ID] = item.getIdCartShop();
        row[NAME] = item.getName();
        row[PRICE] = item.getPrice();
        row[QUANTITY] = item.getQuantity();
        
        return row;
    }
}