package co.unicauca.hexagonal.infraestructure.input.common;

import co.unicauca.hexagonal.infraestructure.output.common.JsonError;
import java.io.IOException;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class ManageAccessSocket {
    /**
     * uso de un socket para comunicarse con el servidor
     */
    private final RestaurantSocket mySocket;

    public ManageAccessSocket() {
        //el costructor crea el socket para poder comunicarse con el servidor
        mySocket = new RestaurantSocket();
    }

    /**
     * establece la conexion con el servidor para una solicitud que se pasa por
     * parametro
     *
     * @param requestJson solicitud al servidor
     * @return verdadero si la solicitud es exitosa, false de lo contrario
     */
    public String procesarConexion(String requestJson) {
        String jsonResponse = null;
        try {
            //se establece la conexion
            mySocket.connect();
            //se envia la solicitud y se recibe una respuesta,
            jsonResponse = mySocket.sendStream(requestJson);
            mySocket.closeStream();
            mySocket.disconnect();
            
            if (jsonResponse.contains("error")) {
                throw new Exception(this.extractMessages(jsonResponse));
            }
        } catch (IOException ex) {
            System.out.println("Error en procesar la conexion " + ex.getMessage());
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            return null;
        }

        return jsonResponse;
    }
    
    /**
     * Extra los mensajes de la lista de errores
     *
     * @param jsonResponse lista de mensajes json
     * @return Mensajes de error
     */
    private String extractMessages(String jsonResponse) {
        var errors = convertJsonToDTo(jsonResponse, JsonError[].class);
        var msjs = "";
        for (var error : errors) {
            msjs += error.getMessage();
        }
        return msjs;
    }
}