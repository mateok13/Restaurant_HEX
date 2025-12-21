package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructRestaurantesHaPed.*;
import co.unicauca.hexagonal.domain.models.Restaurant;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JTable;
import static javax.swing.JTable.AUTO_RESIZE_OFF;
import javax.swing.table.DefaultTableModel;

/**
 * Tabla de los restaurantes donde se hicieron el pedido
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TableRestaurantesHaPed {
    public void ver_tabla(JTable tabla, List<Restaurant> restaurantes) {
        tabla.removeAll();
        tabla.setDefaultRenderer(Object.class, new Render());
        //lista de titulos
        var titulosList = new ArrayList<String>();
        titulosList.add("ID");
        titulosList.add("NOMBRE");
        titulosList.add("CALLE");
        titulosList.add("CARRERA");
        titulosList.add(" ");
        //copiar titulos
        var titulos = new String[titulosList.size()];
        for (var i = 0; i < titulos.length; i++) {
            titulos[i] = titulosList.get(i);
        }
        var data =obtenerMatrizDatos(titulosList,restaurantes);
        DefaultTableModel d = new DefaultTableModel(data, titulos)  {
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        tabla.setAutoResizeMode(AUTO_RESIZE_OFF);
        tabla.setModel(d);
        tabla.setPreferredScrollableViewportSize(tabla.getPreferredSize());
    }
    
    private Object[][] obtenerMatrizDatos(ArrayList<String> titulosList, List<Restaurant> restaurantes) {
        /*se crea la matriz donde las filas son dinamicas pues corresponde
		 * a todos los usuarios, mientras que las columnas son estaticas
		 * correspondiendo a las columnas definidas por defecto
         */
        var tamaño = titulosList.size();
        Object[][] informacion = null;
        //se asignan las plabras clave para que en la clase GestionCeldas se use para asignar el icono correspondiente
        try {
            informacion=new Object[restaurantes.size()][tamaño];
            for (var x = 0; x < informacion.length; x++) {
                var btnPedir = new JButton("Pedir");
                btnPedir.setName("Pedir");
                informacion[x][ID] = restaurantes.get(x).getIdRestaurant() + "";
                informacion[x][NOMBRE] = restaurantes.get(x).getName() + "";
                informacion[x][CALLE] = restaurantes.get(x).getStreet() + "";
                informacion[x][CARRERA] = restaurantes.get(x).getRace() + "";
                informacion[x][PEDIR] = btnPedir;
            }
            
        } catch (Exception e) {
            System.out.println("Error al crear la tabla: "+e.getMessage());
        }
        return informacion;
    }
}
