package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructEspeciales.DESCRIPCION;
import static co.unicauca.hexagonal.client.managetable.StructEspeciales.ELIMINAR;
import static co.unicauca.hexagonal.client.managetable.StructEspeciales.ID;
import static co.unicauca.hexagonal.client.managetable.StructEspeciales.MODIFICAR;
import static co.unicauca.hexagonal.client.managetable.StructEspeciales.NOMBRE;
import static co.unicauca.hexagonal.client.managetable.StructEspeciales.PRECIO;
import co.unicauca.hexagonal.domain.models.DishSpecial;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JTable;
import static javax.swing.JTable.AUTO_RESIZE_OFF;
import javax.swing.table.DefaultTableModel;

/**
 * Tabla de platos especiales
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TablaEspeciales {
    public void ver_tabla(JTable tabla, List<MenuSpecial> especiales) {
        tabla.removeAll();
        tabla.setDefaultRenderer(Object.class, new Render());
        //lista de titulos
        var titulosList = new ArrayList<String>();
        titulosList.add("ID");
        titulosList.add("NOMBRE");
        titulosList.add("DESCRIPCION");
        titulosList.add("PRECIO");
        titulosList.add("");
        titulosList.add(" ");
        //copiar titulos
        var titulos = new String[titulosList.size()];
        for (var i = 0; i < titulos.length; i++) {
            titulos[i] = titulosList.get(i);
        }
        var data =obtenerMatrizDatos(titulosList,especiales.stream().map(menuSpecial -> menuSpecial.getDishSpecials().getFirst()).toList());
        DefaultTableModel d = new DefaultTableModel(data, titulos){
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        tabla.setAutoResizeMode(AUTO_RESIZE_OFF);
        tabla.setModel(d);
        tabla.setPreferredScrollableViewportSize(tabla.getPreferredSize());
    }

    private Object[][] obtenerMatrizDatos(ArrayList<String> titulosList, List<DishSpecial> especiales) {
        /*se crea la matriz donde las filas son dinamicas pues corresponde
		 * a todos los usuarios, mientras que las columnas son estaticas
		 * correspondiendo a las columnas definidas por defecto
         */
        var tamaño = titulosList.size();
        Object[][] informacion = null;
        try {
            informacion = new Object[especiales.size()][tamaño];
            //se asignan las plabras clave para que en la clase GestionCeldas se use para asignar el icono correspondiente
            for (var x = 0; x < informacion.length; x++) {
                var btnModificar = new JButton("modificar");
                btnModificar.setName("modificar");
                var btnEliminar = new JButton("eliminar");
                btnEliminar.setName("eliminar");
                informacion[x][ID] = especiales.get(x).getIdDishSpecial() + "";
                informacion[x][NOMBRE] = especiales.get(x).getName() + "";
                informacion[x][DESCRIPCION] = especiales.get(x).getDescription() + "";
                informacion[x][PRECIO] = especiales.get(x).getPrice() + "";
                informacion[x][ELIMINAR] = btnEliminar;
                informacion[x][MODIFICAR] = btnModificar;
            }
        } catch (Exception e) {
            System.out.println("Error al crear la tabla: "+e.getMessage());
        }
        return informacion;
    }
}
