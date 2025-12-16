package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.Client;
import co.unicauca.hexagonal.domain.models.TypeClientEnum;
import co.unicauca.hexagonal.domain.repositorys.IClientRepository;
import co.unicauca.hexagonal.infraestructure.input.common.MysqlConnectionPool;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
public class ClientRepository implements IClientRepository {

    @Override
    public Client registerClient(Client client) {
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql= "INSERT INTO cliente (cli_nombre, cli_carrera, cli_calle, cli_tipo, cli_contrasenia, cli_foto) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, client.getNombre());
            pstmt.setInt(2, client.getCarrera());
            pstmt.setInt(3, client.getCalle());
            pstmt.setString(4, client.getTipo().toString());
            pstmt.setString(5, client.getContrasenia());
            pstmt.setBytes(6, client.getImagen());
            var result = pstmt.executeUpdate();
            System.out.println("registerClient: " + result);
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al guardar un cliente " 
                    + convertDtoToJson(client), ex);
        }
        return client;
    }

    @Override
    public Client getClientById(int idClient) {
        List<Client> listClients = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT cli_id, cli_nombre, cli_carrera, cli_calle, cli_foto, cli_tipo FROM cliente where cli_id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, idClient);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Client client = new Client();
                client.setIdCliente(rs.getInt(1));
                client.setNombre(rs.getString(2));
                client.setCarrera(rs.getInt(3));
                client.setCalle(rs.getInt(4));
                client.setImagen(rs.getBytes(5));
                client.setTipo(TypeClientEnum.valueOf(rs.getString(6)));
                listClients.add(client);
            }
            System.out.println("getClientById: " + convertDtoToJson(listClients));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener el cliente por id " 
                    + convertDtoToJson(listClients), ex);
        }
        return listClients.getFirst();
    }
    
    @Override
    public List<Client> getAllClients() {
        List<Client> listClients = new ArrayList<>();
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT cli_id, cli_nombre, cli_contrasenia FROM cliente";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Client client = new Client();
                client.setIdCliente(rs.getInt(1));
                client.setNombre(rs.getString(2));
                client.setContrasenia(rs.getString(3));
                listClients.add(client);
            }
            System.out.println("getAllClients: " + convertDtoToJson(listClients));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener toda la lista de clientes " 
                    + convertDtoToJson(listClients), ex);
        }
        return listClients;
    }
}