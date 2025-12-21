package co.unicauca.hexagonal.domain.models;

/**
 * Representa un objeto en bytes mas especificamente imagenes, que se encuentran en la base de datos
 * y serán usadas en el proyecto
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class Resource {
    
    /**
     * nombre del recurso o identificador
     */
    private String name;
    
    /**
     * contenido del recuro en un arreglo de bytes
     */
    private byte[] resource;

    /**
     * constructor por defecto
     */
    public Resource() {}
    
    /**
     * constructor parametrizado
     * @param name nombre del recurso
     * @param resource contenido en bytes
     */
    public Resource(String name, byte[] resource) {
        this.name = name;
        this.resource = resource;
    }
    
    /**
     * Getter y setter
     * @return 
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte[] getResource() {
        return resource;
    }

    public void setResource(byte[] resource) {
        this.resource = resource;
    }   
}