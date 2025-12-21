package co.unicauca.hexagonal.domain.models;

/**
 * representa un cliente de para la aplicacion.
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class Client {
    
    /**
     * identificador incremental del cliente
     */
    private int idClient;
    
    /**
     * nombre del cliente
     */
    private String name;
    
    /**
     * hace referencia a la direccion
     */
    private int race;
    
    /**
     * hace referenca a la direccion
     */
    private int street;
    
    /**
     * para la aplicacion puede ser un comprador o cliente comun, un administrador o due�o de restaurante
     */
    private TypeClientEnum typeClient;
    
    /**
     * el pasword del usuario
     */
    private String password;
    
    /**
     * una imagen que representa al cliente
     */
    private byte [] image;
    
    /**
     * un id de restaurante si es que esta asociado a uno.
     */
    private int idRestaurant;
    
    /**
     * constructor por defecto
     */
    public Client() {};
    
    /**
    * constructor parametrizado
    * @param idClient identificador
    * @param name nombre del usuario
    * @param race direccion
    * @param street direccion
    * @param typeClient administrador o comprador
    * @param password una contrase�a para su cuenta
    * @param image imagen o foto que lo representa
    */
    public Client(int idClient, String name, int race, int street, TypeClientEnum typeClient, String password, byte[] image) {
        this.idClient = idClient;
        this.name = name;
        this.race = race;
        this.street = street;
        this.typeClient = typeClient;
        this.password = password;
        this.image = image;
    }
    
    /**
     * Constructor Parametrizado
     * @param name
     * @param race
     * @param street
     * @param typeClient
     * @param password
     * @param image 
     */
    public Client(String name, int race, int street, TypeClientEnum typeClient, String password, byte[] image) {
        this.name = name;
        this.race = race;
        this.street = street;
        this.typeClient = typeClient;
        this.password = password;
        this.image = image;
    }
    
    /**
     * constructor parametrizado
     * @param name nombre se usuario
     * @param password contrase�a
     */
    public Client(String name, String password) {
       this.name = name;
       this.password = password;
    }

    /**
     * Getter y setter
     * @return 
     */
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

    public TypeClientEnum getTypeClient() {
        return typeClient;
    }

    public void setTypeClient(TypeClientEnum typeClient) {
        this.typeClient = typeClient;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public int getIdRestaurant() {
        return idRestaurant;
    }

    public void setIdRestaurant(int idRestaurant) {
        this.idRestaurant = idRestaurant;
    } 
}