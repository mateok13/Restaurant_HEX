package co.unicauca.hexagonal.infraestructure.output.common;

/**
 *
 * @author fallen
 */
public class ProtocolServer {
    private String resource;
    
    /**
     * Constructor por Defecto
     */
    public ProtocolServer() {}
    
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
}