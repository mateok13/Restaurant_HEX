package co.unicauca.hexagonal.infraestructure.output.repositorys;

import co.unicauca.hexagonal.domain.models.Resource;
import co.unicauca.hexagonal.domain.repositorys.IResourceRepository;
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
public class ResourceRepository implements IResourceRepository {

    @Override
    public Resource getResource(String key) {
        Resource resource = null;
        try (Connection conn = MysqlConnectionPool.startConnection()) {
            String sql = "SELECT rec_nombre, rec_recurso FROM recursos WHERE rec_nombre = ?";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, key);
            var result = pstmt.executeQuery();
            while (result.next()) {
                resource = new Resource(
                                result.getString(1), 
                                result.getBytes(2)
                        );
            }
            System.out.println("getResource: " + convertDtoToJson(resource));
            pstmt.close();
            MysqlConnectionPool.closeConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
            Logger.getLogger(this.getClass().getName()).log(Level.SEVERE, "Error al obtener un recurso por key " 
                    + convertDtoToJson(resource), ex);
        }
        return resource;
    }
}