package co.unicauca.hexagonal.domain.models;

/**
 * Representa un restaurante
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class Restaurant {
    
    /**
     * identificador del restaurante, incremental
     */
    private int idRestaurant;
    
    /**
     * identificador del cleinte o due�o asociado
     */
    private int idClient;
    
    /**
     * codigo del restaurante, o agrupacion
     */
    private String code;
    
    /**
     * cnombre del restaurante
     */
    private String name;
    
    /**
     * imagen en un arreglo de bites que reprentan el restaurante
     */
    private byte[] image;
    
    /**
     * direccion
     */
    private int street;
    
    /**
     *direccion
     */ 
    private int race;
    
    /**
     * constructor por defecto
     */
    public Restaurant() {}
    
    /**
    * constructor parametrizado
    * @param idRestaurant identificador del rataurante
    * @param idClient usuario asociado
    * @param code 
    * @param name
    * @param image imagen que representa el restaurante
    * @param race direccion
    * @param street direccion
    */
    public Restaurant(int idRestaurant, int idClient, String code, String name, byte[] image, int race, int street) {
        this.idRestaurant = idRestaurant;
        this.idClient = idClient;
        this.code = code;
        this.name = name;
        this.image = image;
        this.street = street;
        this.race = race;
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

    public int getIdRestaurant() {
        return idRestaurant;
    }

    public void setIdRestaurant(int idRestaurant) {
        this.idRestaurant = idRestaurant;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
    
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
    
    public int getRace() {
        return race;
    }

    public void setRace(int race) {
        this.race = race;
    }

    public int getStreet() {
        return street;
    }

    public void setStreet(int street) {
        this.street = street;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }   
}