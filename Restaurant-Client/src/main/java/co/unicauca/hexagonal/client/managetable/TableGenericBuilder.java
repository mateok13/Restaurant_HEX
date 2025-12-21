package co.unicauca.hexagonal.client.managetable;

import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import static javax.swing.JTable.AUTO_RESIZE_OFF;

/**
 * Constructor genérico de tablas
 * @param <T> Tipo de datos que contendrá la tabla
 */
public abstract class TableGenericBuilder<T> {
    
    public void buildTable(JTable table, List<T> data) {
        table.removeAll();
        table.setDefaultRenderer(Object.class, new Render());
        
        List<String> columns = this.getColumnNames();
        String[] titles = columns.toArray(String[]::new);
        
        Object[][] arrayData = this.buildDataMatrix(data, columns.size());
        
        DefaultTableModel model = new DefaultTableModel(arrayData, titles) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table.setAutoResizeMode(AUTO_RESIZE_OFF);
        table.setModel(model);
        table.setPreferredScrollableViewportSize(table.getPreferredSize());
    }
    
    /**
     * Define los nombres de las columnas
     * @return 
     */
    protected abstract List<String> getColumnNames();
    
    /**
     * Construye la matriz de datos
     */
    private Object[][] buildDataMatrix(List<T> data, int columnCount) {
        Object[][] informacion = new Object[data.size()][columnCount];
        
        try {
            for (int i = 0; i < data.size(); i++) {
                informacion[i] = this.buildRow(data.get(i), i);
            }
        } catch (Exception e) {
            System.out.println("Error en la creación de la tabla: " + e.getMessage());
        }
        
        return informacion;
    }
    
    /**
     * Construye una fila individual con los datos y botones necesarios
     * @param item
     * @param rowIndex
     * @return 
     */
    protected abstract Object[] buildRow(T item, int rowIndex);
}