package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.CategoryPortionEnum;
import co.unicauca.hexagonal.domain.models.DayOfWeekEnum;
import co.unicauca.hexagonal.domain.models.DishSpecial;
import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import co.unicauca.hexagonal.domain.models.PortionDay;
import co.unicauca.hexagonal.domain.repositorys.IMenuRepository;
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
public class MenuRepository implements IMenuRepository {

    @Override
    public List<MenuDay> getListMenuDay(int idRestaurant, String dayOfWeek) {
        List<MenuDay> listMenuForDays = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT rd.rac_id, rd.rac_tipo, rd.rac_precio, rd.rac_nombre, rd.rac_foto, rd.mend_id, rd.res_id "
                    + "FROM raciondia rd INNER JOIN menudia md ON rd.mend_id = md.mend_id "
                    + "WHERE md.res_id = ? AND md.mend_id = ? AND rd.res_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idRestaurant);
            pstmt.setInt(2, DayOfWeekEnum.valueOf(dayOfWeek).ordinal() + 1);
            pstmt.setInt(3, idRestaurant);
            var result = pstmt.executeQuery();
            while (result.next()) {
                var portion = new PortionDay(
                                result.getInt(1), 
                                CategoryPortionEnum.valueOf(result.getString(2)), 
                                result.getInt(3), 
                                result.getString(4), 
                                result.getBytes(5),
                                result.getInt(6),
                                result.getInt(7)
                        );
                var menuDay = new MenuDay(result.getInt(6), DayOfWeekEnum.valueOf(dayOfWeek), idRestaurant);
                menuDay.setPortions(portion);
                listMenuForDays.add(menuDay);
            }
            System.out.println("getListMenuDay: " + convertDtoToJson(listMenuForDays));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener la lista de menu del dia del restaurante seleccionado " 
                    + convertDtoToJson(listMenuForDays), ex);
        }
        
        return listMenuForDays;
    }

    @Override
    public List<MenuSpecial> getListMenuSpecialByRestaurant(int idRestaurant) {
        List<MenuSpecial> listMenuDishSpecial = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT pe.plae_id, pe.mene_id, pe.plae_nombre, pe.plae_descripcion, pe.plae_precio, pe.plae_foto "
                    + "FROM platoespecial pe INNER JOIN menuespecial me ON pe.mene_id = me.mene_id "
                    + "WHERE me.res_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idRestaurant);
            var result = pstmt.executeQuery();
            while (result.next()) {
                var dishSpecial = new DishSpecial(
                                result.getInt(1), 
                                result.getInt(2), 
                                result.getString(3), 
                                result.getString(4), 
                                result.getInt(5),
                                result.getBytes(6)
                        );
                var menuDishSpecial = new MenuSpecial(result.getInt(2), idRestaurant);
                menuDishSpecial.setDishSpecials(dishSpecial);
                listMenuDishSpecial.add(menuDishSpecial);
            }
            System.out.println("getListMenuSpecial: " + convertDtoToJson(listMenuDishSpecial));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener la lista de menu especial del restaurante seleccionado " 
                    + convertDtoToJson(listMenuDishSpecial), ex);
        }
        
        return listMenuDishSpecial;
    }

    @Override
    public List<MenuDay> getListMenuDayAll(int idRestaurant) {
        List<MenuDay> listMenuForAllDays = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT rd.rac_id, rd.rac_tipo, rd.rac_precio, rd.rac_nombre, rd.rac_foto, rd.mend_id, md.mend_diasem, rd.res_id "
                    + "FROM raciondia rd INNER JOIN menudia md ON rd.mend_id = md.mend_id "
                    + "WHERE md.res_id = ? AND rd.res_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idRestaurant);
            pstmt.setInt(2, idRestaurant);
            var result = pstmt.executeQuery();
            while (result.next()) {
                var portion = new PortionDay(
                                result.getInt(1), 
                                CategoryPortionEnum.valueOf(result.getString(2)), 
                                result.getInt(3), 
                                result.getString(4), 
                                result.getBytes(5),
                                result.getInt(6),
                                result.getInt(8)
                        );
                var menuDay = new MenuDay(result.getInt(6), DayOfWeekEnum.valueOf(result.getString(7)), idRestaurant);
                menuDay.setPortions(portion);
                listMenuForAllDays.add(menuDay);
            }
            System.out.println("getListMenuDayAll: " + convertDtoToJson(listMenuForAllDays));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener la lista de menu de todo los dias del restaurante seleccionado " 
                    + convertDtoToJson(listMenuForAllDays), ex);
        }
        
        return listMenuForAllDays;
    }
}