package co.unicauca.hexagonal.infraestructure.output.common;

/**
 * Protocolo de comunicación entre la aplicación cliente y el servidor
 *
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 * @param <T>
 */
public class Protocol<T> {
    private String resource;
    private String action;
    private T payload;
    
    /**
     * Constructor por Defecto
     * @param <T>
     */
    public <T> Protocol() {}
    
    /**
     * Getter y setter
     * @return 
     */
    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public T getPayload() {
        return this.payload;
    }
    
    public void setPayload(T payload) {
        this.payload = payload;
    }
}