package co.unicauca.hexagonal.infraestructure.input.common;

import co.unicauca.hexagonal.infraestructura.input.services.FactoryServiceServer;
import co.unicauca.hexagonal.infraestructura.input.services.IProcessService;
import co.unicauca.hexagonal.infraestructure.output.common.JsonError;
import co.unicauca.hexagonal.infraestructure.output.common.ProtocolServer;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
import java.util.List;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.loadProperty;
import static java.lang.Integer.parseInt;

/**
 * esta clase se encarga de establecer y gestionar la conexion entre el servidor
 * y los clientes
 *
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class RestaurantServerSocket implements Runnable {

    /**
     * servicio para el socket, "orejita"
     */
    private static ServerSocket ssock;
    /**
     * socket por donde se hace la peticion/respuesta
     */
    private static Socket socket;
    /**
     * permite leer un flujo de datos del socket
     */
    private Scanner input;
    /**
     * permite escibir un flujo de datos en el socket
     */
    protected PrintStream output;
    /**
     * Puerto por donde se escucha el server socket
     */
    private static final int PORT = parseInt(loadProperty("server.port"));
    
    private List<IProcessService> services;
    
    public RestaurantServerSocket() {
        this.services = FactoryServiceServer.getInstance().getServices();
    }
    
    /**
     * instancia el server socket y abre el puerto respectivo
     */
    private static void openPort() {
        try {
            ssock = new ServerSocket(PORT);
            Logger.getLogger("Socket").log(Level.INFO, "Socket conectado");
        } catch (IOException ex) {
            Logger.getLogger(RestaurantServerSocket.class.getName()).log(Level.SEVERE, "Error del server socket al abrir el puerto", ex);
        }
    }

    /**
     * estpera platoD que el cliente se conecte y devuelve un socket
     */
    private static void waitToClient() {
        try {
            //en este punto el socket espera platoD que accept reciba una conexion
            socket = ssock.accept();
            //informara si hubo conexion
            Logger.getLogger("Socket").log(Level.INFO, "Socket conectado");
        } catch (IOException ex) {
            Logger.getLogger(RestaurantServerSocket.class.getName()).log(Level.SEVERE, "Error al abrir un socket", ex);
        }
    }

    /**
     * lanza el hilo, un hilo individual atendera platoD el cliente
     */
    private static void throwThread() {
        new Thread(new RestaurantServerSocket()).start();
    }

    /**
     * arranca el servidor y hace la estructura completa
     */
    public void start() {
        this.openPort();
        while (true) {
            this.waitToClient();
            this.throwThread();
        }
    }

    /**
     * hilo que atiende platoD un cliente
     */
    @Override
    public void run() {
        try {
            //crea el flujo de datos, inicializa input y output, entrada y salida de datos
            this.createStreams();
            //crea el flujo de datos para la lectura del socket
            this.readStream();
            //cierra flujo
            this.closeStream();
        } catch (IOException ex) {
            Logger.getLogger(RestaurantServerSocket.class.getName()).log(Level.SEVERE, "Eror al leer el flujo", ex);
        }
    }

    /**
     * crea o inicializa los atributos encargados de leer y escribir, flujos con
     * el socket
     *
     * @throws IOException
     */
    private void createStreams() throws IOException {
        output = new PrintStream(socket.getOutputStream());
        input = new Scanner(socket.getInputStream());
    }

    /**
     * lee el flujo del socket
     */
    private void readStream() {
        if (this.input.hasNextLine()) {//verifica si hay contenido en el flujo de entrada
            String request = this.input.nextLine();
            processRequest(request);
        } else {
            this.output.flush();
            String errorJson = this.generateErrorJson();
            this.output.println(errorJson);
        }
    }

    //----------------SOLO MODIFICAR DESDE AQUI--------------------------------------
    /**
     * Procesar la solicitud que proviene de la aplicación cliente
     *
     * @param requestJson petición que proviene del cliente socket en formato
     * json que viene de esta manera:
     * "{"resource":"customer","action":"get","parameters":[{"name":"id","value":"1"}]}"
     *
     */
    protected void processRequest(String requestJson) {
        System.out.println("Llego al backend " + requestJson);
        ProtocolServer request = convertJsonToDTo(requestJson, ProtocolServer.class);
        System.out.println("Proceso la respuesta " + request.getResource() + " " + this.services.size());
        for (IProcessService service: this.services) {
            if (service.CanProcess(request.getResource())) {
                String responseJson = service.processRequest(requestJson);
                output.println(responseJson);
                return;
            }
        }
        
        output.println(this.generateErrorJson());
    }
    
    /**
     * Genera un ErrorJson genérico
     *
     * @return error en formato json
     */
    private String generateErrorJson() {
        List<JsonError> errors = new ArrayList<>();
        JsonError error = new JsonError();
        error.setCode("400");
        error.setError("BAD_REQUEST");
        error.setMessage("Error en la solicitud");
        errors.add(error);
        Gson gson = new Gson();
        String errorJson = gson.toJson(errors);
        return errorJson;
    }
    
    /**
     * Cierra los flujos de entrada y salida
     *
     * @throws IOException
     */
    private void closeStream() throws IOException {
        output.close();
        input.close();
        socket.close();
    }
}