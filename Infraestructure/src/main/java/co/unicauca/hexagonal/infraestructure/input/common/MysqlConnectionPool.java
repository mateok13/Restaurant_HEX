package co.unicauca.hexagonal.infraestructure.input.common;

import java.sql.Connection;
import co.unicauca.hexagonal.infraestructure.output.common.Utility;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author fallen
 */
public class MysqlConnectionPool {
    private static Connection connection;
    
    public static Connection startConnection() throws SQLException {
        try {
            Class.forName(Utility.loadProperty("server.db.driver"));
            //crea una instancia de la controlador de la base de datos
            //estos datos estan quemados en el archivo propertis, si la base de datos cambia propertis debe modificarse
            String url = Utility.loadProperty("server.db.url");
            String username = Utility.loadProperty("server.db.username"); //usuario de la base de datos
            String pwd = Utility.loadProperty("server.db.password");//contraseña de usuario
            //se establece la coneccion con los datos previos
            connection = DriverManager.getConnection(url, username, pwd);
            
            System.out.println("Pool de conexiones MySQL inicializado.");
        } catch (SQLException | ClassNotFoundException ex) {
            System.getLogger(MysqlConnectionPool.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return connection;
    }

// TODO: IMPLEMENT INSERT, UPDATE, DELETE generic here
//    public static <T> PreparedStatement buildInsert(T objBuild, String tableName) {
//        PreparedStatement pstmt = null;
//        try {
//            Class<?> clazz = objBuild.getClass();
//            Field[] fields = clazz.getDeclaredFields();
//            
//            List<String> columnNames = new ArrayList<>();
//            List<Object> values = new ArrayList<>();
//            
//            for (Field f : fields) {
//            f.setAccessible(true);
//            Column annotation = f.getAnnotation(Column.class);
//
//            if (annotation != null) {
//                columnNames.add(annotation.name());
//                values.add(f.get(objBuild));
//            }
//        }
//            
//            String sql = "INSERT INTO " + tableName + " (" +
//                    String.join(",", columnNames) + ") VALUES (" +
//                    columnNames.stream().map(x -> "?").collect(Collectors.joining(",")) +
//                    ")";
//            pstmt = connection.prepareStatement(sql);
//        } catch (SQLException ex) {
//            System.getLogger(MysqlConnectionPool.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
//        }
//        return pstmt;
//    }
    
    public static void closeConnection() throws SQLException {
        connection.close();
    }
}
