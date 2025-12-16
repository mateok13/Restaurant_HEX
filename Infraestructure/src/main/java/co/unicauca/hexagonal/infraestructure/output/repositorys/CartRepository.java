package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.CartShop;
import co.unicauca.hexagonal.domain.repositorys.ICartRepository;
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
public class CartRepository implements ICartRepository {

    @Override
    public List<CartShop> getCartPortionDayByClientOrder(int idClient, int idOrder) {
        List<CartShop> listCart = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT rped.racp_id, rdia.rac_nombre, rdia.rac_precio, rped.rac_cantidad "
                        + "FROM pedido ped INNER JOIN racionpedido rped ON ped.ped_id = rped.ped_id "
                        + "INNER JOIN raciondia rdia ON rped.rac_id = rdia.rac_id "
                        + "WHERE ped.ped_id = ? and ped.cli_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idOrder);
            pstmt.setInt(2, idClient);
            var result = pstmt.executeQuery();
            while (result.next()) {
                listCart.add(
                        new CartShop(result.getInt(1), result.getString(2), result.getInt(3), result.getInt(4))
                );
            }
            System.out.println("getCartPortionDayByClientOrder: " + convertDtoToJson(listCart));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener una lista de porciones "
                     + convertDtoToJson(listCart), ex);
        }
        return listCart;
    }

    @Override
    public List<CartShop> getCartDishSpecialByClientOrder(int idClient, int idOrder) {
        List<CartShop> listCart = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT pep.plaep_id, pe.plae_nombre, pe.plae_precio, pep.plae_cantidad "
                        + "FROM pedido ped INNER JOIN platoespecialpedido pep ON ped.ped_id = pep.ped_id "
                        + "INNER JOIN platoespecial pe ON pep.plae_id = pe.plae_id "
                        + "WHERE ped.ped_id = ? and ped.cli_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idOrder);
            pstmt.setInt(2, idClient);
            var result = pstmt.executeQuery();
            while (result.next()) {
                listCart.add(
                        new CartShop(result.getInt(1), result.getString(2), result.getInt(3), result.getInt(4))
                );
            }
            System.out.println("getCartDishSpecialByClientOrder: " + convertDtoToJson(listCart));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener una lista de platos especiales " 
                    + convertDtoToJson(listCart), ex);
        }
        return listCart;
    }
}