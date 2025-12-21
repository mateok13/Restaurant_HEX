package co.unicauca.hexagonal.client.managetable;

import static co.unicauca.hexagonal.client.managetable.StructRaciones.DIA;
import static co.unicauca.hexagonal.client.managetable.StructRaciones.ELIMINAR;
import static co.unicauca.hexagonal.client.managetable.StructRaciones.ID;
import static co.unicauca.hexagonal.client.managetable.StructRaciones.MODIFICAR;
import static co.unicauca.hexagonal.client.managetable.StructRaciones.NOMBRE;
import static co.unicauca.hexagonal.client.managetable.StructRaciones.PRECIO;
import static co.unicauca.hexagonal.client.managetable.StructRaciones.TIPO;
import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.PortionDay;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JTable;
import static javax.swing.JTable.AUTO_RESIZE_OFF;
import javax.swing.table.DefaultTableModel;

/**
 * Tabla de raciones
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class TablaRaciones {
    public void ver_tabla(JTable tabla, List<MenuDay> raciones) {
        tabla.removeAll();
        tabla.setDefaultRenderer(Object.class, new Render());
        //lista de titulos
        var titulosList = new ArrayList<String>();
        titulosList.add("ID");
        titulosList.add("NOMBRE");
        titulosList.add("DIA");
        titulosList.add("TIPO");
        titulosList.add("PRECIO");
        titulosList.add(" ");
        titulosList.add(" ");
        //copiar titulos
        var titulos = new String[titulosList.size()];
        for (var i = 0; i < titulos.length; i++) {
            titulos[i] = titulosList.get(i);
        }
        var data =obtenerMatrizDatos(titulosList,raciones.stream().map(rac -> rac.getPortions().getFirst()).toList());
        DefaultTableModel d = new DefaultTableModel(data, titulos)  {
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        tabla.setAutoResizeMode(AUTO_RESIZE_OFF);
        tabla.setModel(d);
        tabla.setPreferredScrollableViewportSize(tabla.getPreferredSize());
    }

    private Object[][] obtenerMatrizDatos(ArrayList<String> titulosList, List<PortionDay> raciones) {
        /*se crea la matriz donde las filas son dinamicas pues corresponde
		 * a todos los usuarios, mientras que las columnas son estaticas
		 * correspondiendo a las columnas definidas por defecto
         */
        var tamaño = titulosList.size();
        Object[][] informacion = null;
        //se asignan las plabras clave para que en la clase GestionCeldas se use para asignar el icono correspondiente
        try {
            informacion=new Object[raciones.size()][tamaño];
            for (var x = 0; x < informacion.length; x++) {
                var btnModificar = new JButton("modificar");
                btnModificar.setName("modificar");
                btnModificar.setEnabled(true);
                var btnEliminar = new JButton("eliminar");
                btnEliminar.setName("eliminar");
                btnEliminar.setEnabled(true);
                informacion[x][ID] = raciones.get(x).getIdPortionDay() + "";
                informacion[x][NOMBRE] = raciones.get(x).getName() + "";
                informacion[x][TIPO] = raciones.get(x).getCategoryPortion() + "";
                informacion[x][PRECIO] = raciones.get(x).getPrice() + "";
                informacion[x][DIA] = raciones.get(x).getIdMenuDay() + "";
                informacion[x][MODIFICAR] = btnModificar;
                informacion[x][ELIMINAR] = btnEliminar;
            }
        } catch (Exception e) {
            System.out.println("Error al crear la tabla: "+e.getMessage());
        }
        return informacion;
    }
}
