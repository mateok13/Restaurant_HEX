package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.Delivery;
import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.domain.models.PortionOrder;
import co.unicauca.hexagonal.domain.models.StatusOrderEnum;
import co.unicauca.hexagonal.domain.repositorys.IOrderRepository;
import co.unicauca.hexagonal.infraestructure.input.common.MysqlConnectionPool;
import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.time.LocalDateTime;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;

/**
 *
 * @author fallen
 */
public class OrderRepository implements IOrderRepository {

    @Override
    public Order addOrder(Order order) {
        Order orderSaved = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "INSERT INTO pedido (cli_id, res_id) "
                    + "VALUES (?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, order.getIdClient());
            pstmt.setInt(2, order.getIdRestaurant());
            var result = pstmt.executeUpdate();
            System.out.println("AddOrder: " + result);
            orderSaved = order;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al guardar un pedido" 
                    + convertDtoToJson(orderSaved), ex);
        } 
        return orderSaved;
    }

    @Override
    public Order updateOrder(Order order, int orderId) {
        Order orderUpdate = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "UPDATE pedido SET ped_estado = ?, "
                    + "ped_fecha_creado = ?, ped_fecha_pagado = ? WHERE ped_id = ? "
                    + "AND cli_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, order.getStatusOrder().toString());
            pstmt.setObject(2, order.getDateCreated());
            pstmt.setObject(3, order.getDatePayed());
            pstmt.setInt(4, orderId);
            pstmt.setInt(5, order.getIdClient());
            var result = pstmt.executeUpdate();
            System.out.println("updateorder: " + result);
            orderUpdate = order;
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al guardar un pedido" 
                    + convertDtoToJson(orderUpdate), ex);
        } 
        return orderUpdate;
    }

    @Override
    public List<Order> getListOrder(int idRestaurant) {
        List<Order> orderListByRestaurant = new ArrayList<Order>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT p.ped_id, p.cli_id, p.res_id, p.ped_estado, p.ped_fecha_creado, p.ped_fecha_pagado "
                    + "FROM pedido p WHERE p.res_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idRestaurant);
            var result = pstmt.executeQuery();
            while (result.next()) {
                orderListByRestaurant.add(
                        new Order(
                                result.getInt(1), 
                                result.getInt(2), 
                                result.getInt(3), 
                                StatusOrderEnum.valueOf(result.getString(4)), 
                                result.getObject(5, LocalDateTime.class),
                                result.getObject(6, LocalDateTime.class)
                        )
                );
            }
            System.out.println("getListOrder: " + convertDtoToJson(orderListByRestaurant));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener toda la lista de pedidos por id restaurante" 
                    + convertDtoToJson(orderListByRestaurant), ex);
        }
        return orderListByRestaurant;
    }

    @Override
    public List<Order> getOrderAll() {
        List<Order> orderListAll = new ArrayList<Order>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT p.ped_id, p.cli_id, p.res_id, p.ped_estado, p.ped_fecha_creado, p.ped_fecha_pagado "
                    + "FROM pedido p";
            var pstmt = conn.prepareStatement(sql);
            var result = pstmt.executeQuery();
            while (result.next()) {
                orderListAll.add(
                        new Order(
                                result.getInt(1), 
                                result.getInt(2), 
                                result.getInt(3), 
                                StatusOrderEnum.valueOf(result.getString(4)), 
                                result.getObject(5, LocalDateTime.class),
                                result.getObject(6, LocalDateTime.class)
                        )
                );
            }
            System.out.println("getOrderAll: " + convertDtoToJson(orderListAll));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener toda la lista de pedidos " 
                    + convertDtoToJson(orderListAll), ex);
        }
        return orderListAll;
    }

    @Override
    public List<Order> getListHistoryOrder(int idClient, StatusOrderEnum status) {
        List<Order> orderListHistory = new ArrayList<Order>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT p.ped_id, p.cli_id, p.res_id, p.ped_estado, p.ped_fecha_creado, p.ped_fecha_pagado "
                    + "FROM pedido p WHERE p.cli_id = ? AND p.ped_estado = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idClient);
            pstmt.setString(2, status.toString());
            var result = pstmt.executeQuery();
            while (result.next()) {
                orderListHistory.add(
                        new Order(
                                result.getInt(1), 
                                result.getInt(2), 
                                result.getInt(3), 
                                StatusOrderEnum.valueOf(result.getString(4)), 
                                result.getObject(5, LocalDateTime.class),
                                result.getObject(6, LocalDateTime.class)
                        )
                );
            }
            System.out.println("getListHistoryOrder: " + convertDtoToJson(orderListHistory));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener toda la lista de historicos de pedidos " 
                    + convertDtoToJson(orderListHistory), ex);
        }
        return orderListHistory;
    }

    @Override
    public boolean deleteOrder(int idOrder) {
        boolean isDeleteOrder = false;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "DELETE FROM pedido p WHERE p.ped_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idOrder);
            var result = pstmt.executeUpdate();
            isDeleteOrder = result > 0;
            
            System.out.println("deleteOrder: " + convertDtoToJson(isDeleteOrder));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al eliminar un pedido" 
                    + convertDtoToJson(isDeleteOrder), ex);
        }
        return isDeleteOrder;
    }

    @Override
    public Delivery getPriceDomicileOrder(int idClient, int idOrder) {
        Delivery delivery = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT res.res_codigo, "
                    + "SQRT(POW(res.res_calle - cli.cli_calle, 2) + "
                    + "POW(res.res_carrera - cli.cli_carrera, 2)) "
                    + "FROM pedido ped INNER JOIN restaurante res ON ped.res_id = res.res_id "
                    + "INNER JOIN cliente cli ON ped.cli_id = cli.cli_id "
                    + "LEFT JOIN racionpedido racp ON ped.ped_id = racp.ped_id "
                    + "LEFT JOIN raciondia racd ON racp.rac_id = racd.rac_id "
                    + "LEFT JOIN platoespecialpedido pep ON ped.ped_id = pep.ped_id "
                    + "LEFT JOIN platoespecial pe ON pep.plae_id = pe.plae_id "
                    + "WHERE ped.cli_id = ? AND ped.ped_id = ? "
                    + "GROUP BY ped.ped_id, res.res_codigo, res.res_calle, res.res_carrera, cli.cli_calle, cli.cli_carrera";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idClient);
            pstmt.setInt(2, idOrder);
            var result = pstmt.executeQuery();
            while(result.next()) {
                delivery = new Delivery(0, result.getDouble(2), result.getString(1));
            }
            System.out.println("getPriceDomicileOrder: " + convertDtoToJson(delivery));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch(SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener el impuesto de un restaurante por su domicilio " 
                    + convertDtoToJson(delivery), ex);
        }
        return delivery;
    }
    
    
    @Override
    public Delivery getRestaurantTax(int idClient, int idOrder) {
        Delivery delivery = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT res.res_codigo, "
                    + "SUM(racd.rac_precio * racp.rac_cantidad), "
                    + "SUM(pe.plae_precio * pep.plae_cantidad), "
                    + "SQRT(POW(res.res_calle - cli.cli_calle, 2) + "
                    + "POW(res.res_carrera - cli.cli_carrera, 2)) "
                    + "FROM pedido ped INNER JOIN restaurante res ON ped.res_id = res.res_id "
                    + "INNER JOIN cliente cli ON ped.cli_id = cli.cli_id "
                    + "LEFT JOIN racionpedido racp ON ped.ped_id = racp.ped_id "
                    + "LEFT JOIN raciondia racd ON racp.rac_id = racd.rac_id "
                    + "LEFT JOIN platoespecialpedido pep ON ped.ped_id = pep.ped_id "
                    + "LEFT JOIN platoespecial pe ON pep.plae_id = pe.plae_id "
                    + "WHERE ped.cli_id = ? AND ped.ped_id = ? "
                    + "GROUP BY ped.ped_id, res.res_codigo, res.res_calle, res.res_carrera, cli.cli_calle, cli.cli_carrera";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idClient);
            pstmt.setInt(2, idOrder);
            var result = pstmt.executeQuery();
            while(result.next()) {
                delivery = new Delivery(result.getDouble(2) + result.getDouble(3), result.getDouble(4), result.getString(1));
            }
            System.out.println("getRestaurantTax: " + convertDtoToJson(delivery));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch(SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener el impuesto de un restaurante por su domicilio " 
                    + convertDtoToJson(delivery), ex);
        }
        return delivery;
    }

    @Override
    public PortionOrder addPortionOrder(PortionOrder portionOrder) {
        PortionOrder portionOrderAdded = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
             String sql = "INSERT INTO racionpedido (ped_id, rac_id, rac_cantidad) "
                     + "VALUES (?, ?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, portionOrder.getIdOrder());
            pstmt.setInt(2, portionOrder.getIdPortionDay());
            pstmt.setInt(3, portionOrder.getQuantity());
            
            var result = pstmt.executeUpdate();
            portionOrderAdded = portionOrder;
            
            System.out.println("addPortionOrder: " + convertDtoToJson(portionOrderAdded));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al agregar la racion de un domicilio" 
                    + convertDtoToJson(portionOrderAdded), ex);
        }
        return portionOrderAdded;
    }

    @Override
    public PortionOrder updatePortionOrder(PortionOrder portionOrder, int idPortionOrder) {
        PortionOrder portionOrderUpdated = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
             String sql = "UPDATE racionpedido SET rac_cantidad = ? WHERE racp_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, portionOrder.getQuantity());
            pstmt.setInt(2, idPortionOrder);
            
            var result = pstmt.executeUpdate();
            portionOrderUpdated = portionOrder;
            
            System.out.println("updatePortionOrder: " + convertDtoToJson(portionOrderUpdated));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al agregar la racion de un domicilio" 
                    + convertDtoToJson(portionOrderUpdated), ex);
        }
        return portionOrderUpdated;
    }

    @Override
    public boolean deletePortionOrder(int idPortionOrder) {
        boolean isDeletePortionOrder = false;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
             String sql = "DELETE FROM racionpedido WHERE racp_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idPortionOrder);
            
            var result = pstmt.executeUpdate();
            isDeletePortionOrder = result > 0;
            
            System.out.println("deletePortionOrder: " + convertDtoToJson(isDeletePortionOrder));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al eliminar la racion de un domicilio" 
                    + convertDtoToJson(isDeletePortionOrder), ex);
        }
        return isDeletePortionOrder;
    }

    @Override
    public DishSpecialOrder addDishSpecialOrder(DishSpecialOrder dishSpecialOrder) {
        DishSpecialOrder dishSpecialOrderAdded = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
             String sql = "INSERT INTO platoespecialpedido (ped_id, plae_id, plae_cantidad) "
                     + "VALUES (?, ?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, dishSpecialOrder.getIdOrder());
            pstmt.setInt(2, dishSpecialOrder.getIdDishSpecial());
            pstmt.setInt(3, dishSpecialOrder.getQuantity());
            
            var result = pstmt.executeUpdate();
            dishSpecialOrderAdded = dishSpecialOrder;
            
            System.out.println("addDishSpecialOrder: " + convertDtoToJson(dishSpecialOrderAdded));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al agregar el plato especial de un domicilio" 
                    + convertDtoToJson(dishSpecialOrderAdded), ex);
        }
        return dishSpecialOrderAdded;
    }

    @Override
    public DishSpecialOrder updateDishSpecialOrder(DishSpecialOrder dishSpecialOrder, int idDishSpecialOrder) {
        DishSpecialOrder dishSpecialOrderUpdated = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
             String sql = "UPDATE platoespecialpedido SET plae_cantidad = ? WHERE plaep_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, dishSpecialOrder.getQuantity());
            pstmt.setInt(2, idDishSpecialOrder);
            
            var result = pstmt.executeUpdate();
            dishSpecialOrderUpdated = dishSpecialOrder;
            
            System.out.println("updateDishSpecialOrder: " + convertDtoToJson(dishSpecialOrderUpdated));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al actualizar el plato especial de un domicilio" 
                    + convertDtoToJson(dishSpecialOrderUpdated), ex);
        }
        return dishSpecialOrderUpdated;
    }

    @Override
    public boolean deleteDishSpecialOrder(int idDishSpecialOrder) {
        boolean isDeleteDishSpecialOrder = false;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
             String sql = "DELETE FROM platoespecialpedido WHERE plaep_id = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idDishSpecialOrder);
            
            var result = pstmt.executeUpdate();
            isDeleteDishSpecialOrder = result > 0;
            
            System.out.println("deleteDishSpecialOrder: " + convertDtoToJson(isDeleteDishSpecialOrder));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al eliminar el plato especial de un domicilio" 
                    + convertDtoToJson(isDeleteDishSpecialOrder), ex);
        }
        return isDeleteDishSpecialOrder;
    }

    @Override
    public int getSumAllOrder(int idClient, int idOrder) {
        var sumAllOrder = 0;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
             String sql = "SELECT res.res_codigo, "
                    + "SUM(racd.rac_precio * racp.rac_cantidad), "
                    + "SUM(pe.plae_precio * pep.plae_cantidad) "
                    + "FROM pedido ped INNER JOIN restaurante res ON ped.res_id = res.res_id "
                    + "INNER JOIN cliente cli ON ped.cli_id = cli.cli_id "
                    + "LEFT JOIN racionpedido racp ON ped.ped_id = racp.ped_id "
                    + "LEFT JOIN raciondia racd ON racp.rac_id = racd.rac_id "
                    + "LEFT JOIN platoespecialpedido pep ON ped.ped_id = pep.ped_id "
                    + "LEFT JOIN platoespecial pe ON pep.plae_id = pe.plae_id "
                    + "WHERE ped.cli_id = ? AND ped.ped_id = ? ";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idClient);
            pstmt.setInt(2, idOrder);
            
            var result = pstmt.executeQuery();
            while (result.next()) {
                sumAllOrder = result.getInt(2) + result.getInt(3);
            }
            
            System.out.println("getSumAllOrder: " + convertDtoToJson(sumAllOrder));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (Exception ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener la suma de platos y porciones de un domicilio" 
                    + convertDtoToJson(sumAllOrder), ex);
        }
        return sumAllOrder;
    }
}