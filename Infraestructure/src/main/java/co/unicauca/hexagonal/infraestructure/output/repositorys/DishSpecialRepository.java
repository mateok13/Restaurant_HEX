package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.DishSpecial;
import co.unicauca.hexagonal.domain.repositorys.IDishSpecialRepository;
import co.unicauca.hexagonal.infraestructure.input.common.MysqlConnectionPool;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;

/**
 *
 * @author fallen
 */
public class DishSpecialRepository implements IDishSpecialRepository {
        
    @Override
    public DishSpecial getMenuSpecialByRestaurant(int idRestaurant) {
        DishSpecial menuDishSpecialFound = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT me.mene_id, me.res_id FROM menuespecial me WHERE me.res_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idRestaurant);
            var result = pstmt.executeQuery();
            while (result.next()) {
                menuDishSpecialFound = new DishSpecial();
                menuDishSpecialFound.setIdMenuDishSpecial(result.getInt(1));
                menuDishSpecialFound.setRestaurantId(result.getInt(2));
            }
            System.out.println("getMenuSpecialByRestaurant: " + convertDtoToJson(menuDishSpecialFound));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener la lista de menu especial del restaurante seleccionado " 
                    + convertDtoToJson(menuDishSpecialFound), ex);
        }
        
        return menuDishSpecialFound;
    }

    @Override
    public DishSpecial saveDishSpecial(DishSpecial dishSpecial) {
        DishSpecial dishSpecialSaved = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "INSERT INTO platoespecial (mene_id, plae_nombre, plae_foto, plae_descripcion, plae_precio) "
                    + "VALUES (?, ?, ?, ?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, dishSpecial.getIdMenuDishSpecial());
            pstmt.setString(2, dishSpecial.getName());
            pstmt.setBytes(3, dishSpecial.getImage());
            pstmt.setString(4, dishSpecial.getDescription());
            pstmt.setInt(5, dishSpecial.getPrice());
            var result = pstmt.executeUpdate();
            System.out.println("saveDishSpecial: " + result);
            dishSpecialSaved = dishSpecial;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al guardar un plato especial " 
                    + convertDtoToJson(dishSpecialSaved), ex);
        }
        return dishSpecialSaved;
    }

    @Override
    public DishSpecial updateDishSpecial(DishSpecial dishSpecial, int idDishSpecial) {
        DishSpecial dishSpecialUpdated = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "UPDATE platoespecial SET mene_id = ?, plae_nombre = ?, plae_foto = ?, "
                    + "plae_descripcion = ?, plae_precio = ? WHERE plaeid = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, dishSpecial.getIdMenuDishSpecial());
            pstmt.setString(2, dishSpecial.getName());
            pstmt.setBytes(3, dishSpecial.getImage());
            pstmt.setString(4, dishSpecial.getDescription());
            pstmt.setInt(5, dishSpecial.getPrice());
            pstmt.setInt(6, idDishSpecial);
            var result = pstmt.executeUpdate();
            System.out.println("updateDishSpecial: " + result);
            dishSpecialUpdated = dishSpecial;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al actualizar un plato especial " 
                    + convertDtoToJson(dishSpecialUpdated), ex);
        }
        return dishSpecialUpdated;
    }

    @Override
    public boolean deleteDishSpecial(int idDishSpecial) {
        boolean isDishSpecialDelete = false;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "DELETE FROM platoespecial WHERE plaeid = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idDishSpecial);
            var result = pstmt.executeUpdate();
            System.out.println("deleteDishSpecial: " + result);
            isDishSpecialDelete = result > 0;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al eliminar un plato especial " 
                    + convertDtoToJson(isDishSpecialDelete), ex);
        }
        return isDishSpecialDelete;
    }
}