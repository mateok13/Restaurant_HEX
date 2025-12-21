package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.PortionDay;
import co.unicauca.hexagonal.domain.repositorys.IPortionRepository;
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
public class PortionRepository implements IPortionRepository {

    @Override
    public PortionDay savePortionDay(PortionDay portionDay, int idRestaurant) {
        PortionDay portionSaved = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "INSERT INTO raciondia (mend_id, rac_tipo, rac_precio, rac_nombre, rac_foto, res_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, portionDay.getIdMenuDay());
            pstmt.setString(2, portionDay.getCategoryPortion().toString());
            pstmt.setInt(3, portionDay.getPrice());
            pstmt.setString(4, portionDay.getName());
            pstmt.setBytes(5, portionDay.getImage());
            pstmt.setInt(6, idRestaurant);
            var result = pstmt.executeUpdate();
            System.out.println("savePortionDay: " + result);
            portionSaved = portionDay;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al guardar un racion del dia " 
                    + convertDtoToJson(portionSaved), ex);
        }
        return portionSaved;
    }

    @Override
    public PortionDay updatePortionDay(PortionDay portionDay, int idPortionDay) {
        PortionDay portionUpdated = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "UPDATE raciondia SET mend_id = ?, rac_tipo = ?, rac_precio = ?, rac_nombre = ?, "
                    + "rac_foto = ?, res_id = ? WHERE rac_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, portionDay.getIdMenuDay());
            pstmt.setString(2, portionDay.getCategoryPortion().toString());
            pstmt.setInt(3, portionDay.getPrice());
            pstmt.setString(4, portionDay.getName());
            pstmt.setBytes(5, portionDay.getImage());
            pstmt.setInt(6, portionDay.getIdRestaurant());
            pstmt.setInt(7, idPortionDay);
            var result = pstmt.executeUpdate();
            System.out.println("updatePortionDay: " + result);
            portionUpdated = portionDay;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al actualizar una racion del dia " 
                    + convertDtoToJson(portionUpdated), ex);
        }
        return portionUpdated;
    }

    @Override
    public boolean deletePortionDay(int idPortionDay) {
        boolean isPortionDayDelete = false;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "DELETE FROM raciondia WHERE rac_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idPortionDay);
            var result = pstmt.executeUpdate();
            System.out.println("updatePortionDay: " + result);
            isPortionDayDelete = result > 0;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al eleminar una racion del dia " 
                    + convertDtoToJson(isPortionDayDelete), ex);
        }
        return isPortionDayDelete;
    }
}