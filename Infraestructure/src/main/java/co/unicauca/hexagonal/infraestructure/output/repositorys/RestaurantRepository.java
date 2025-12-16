package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.Restaurant;
import co.unicauca.hexagonal.domain.repositorys.IRestaurantRepository;
import co.unicauca.hexagonal.infraestructure.input.common.MysqlConnectionPool;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;

/**
 *
 * @author fallen
 */
public class RestaurantRepository implements IRestaurantRepository {

    @Override
    public List<Restaurant> getAllRestaurant() {
        List<Restaurant> listRestaurants = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT res_id, cli_id, res_codigo, res_nombre, res_foto, res_calle, res_carrera "
                             + "FROM restaurante";
            var pstmt = conn.prepareStatement(sql);
            var result = pstmt.executeQuery();
            while (result.next()) {
                listRestaurants.add(
                        new Restaurant(
                                result.getInt(1), 
                                result.getInt(2), 
                                result.getString(3), 
                                result.getString(4), 
                                result.getBytes(5),
                                result.getInt(6),
                                result.getInt(7)
                        )
                );
            }
            System.out.println("getAllRestaurant: " + convertDtoToJson(listRestaurants));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener toda la lista de restaurantes " 
                    + convertDtoToJson(listRestaurants), ex);
        }
        return listRestaurants;
    }

    @Override
    public Restaurant getRestaurant(int idRestaurant) {
        Restaurant restaurant = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT res_id, cli_id, res_codigo, res_nombre, res_foto, res_carrera, res_calle "
                    + "FROM restaurante WHERE res_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idRestaurant);
            var result = pstmt.executeQuery();
            while (result.next()) {
                restaurant = new Restaurant(
                                result.getInt(1), 
                                result.getInt(2), 
                                result.getString(3), 
                                result.getString(4), 
                                result.getBytes(5),
                                result.getInt(6),
                                result.getInt(7)
                        );
            }
            System.out.println("getRestaurant: " + convertDtoToJson(restaurant));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener un restaurante por id " 
                    + convertDtoToJson(restaurant), ex);
        }
        return restaurant;
    }

    @Override
    public Restaurant saveRestaurant(Restaurant restaurant) {
        Restaurant restaurantSaved = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "INSERT INTO restaurante (res_id, res_codigo, res_nombre, res_foto, res_carrera, res_calle) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, restaurant.getIdCliente());
            pstmt.setString(2, restaurant.getCodigo());
            pstmt.setString(3, restaurant.getNombre());
            pstmt.setBytes(4, restaurant.getImagen());
            pstmt.setInt(5, restaurant.getCarrera());
            pstmt.setInt(6, restaurant.getCalle());
            var result = pstmt.executeUpdate();
            System.out.println("saveRestaurant: " + result);
            restaurantSaved = restaurant;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al guardar un restaurante " 
                    + convertDtoToJson(restaurantSaved), ex);
        }
        return restaurantSaved;
    }
}