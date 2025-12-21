package co.unicauca.hexagonal.domain.models;

/**
 * Representa un plato especial
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class DishSpecial {
    
    /**
     * identificador del menu al que esta asociado
     */
    private int idMenuDishSpecial;
    
    /**
     * identificador del plato especial
     */
    private int idDishSpecial;
    
    /**
     * nombre del plato
     */
    private String name;
    
    /**
     * breve descripcion del plato
     */
    private String description;
    
    /**
     * costo del plato
     */
    private int price;
    
    /**
     * array de bytes que representan la imagen de plato
     */
    private byte [] image;
    
    /**
     * Identificador del restaurant asociado al plato
     */
    private int restaurantId;
    
    /**
     * constructor por defecto
     */
    public DishSpecial() {};
    
    /**
     * contructor parametrizado para la creacion de un plato especial
     * @param description descripcion que tendrta el plato
     * @param idDishSpecial
     * @param name nombre del plato
     * @param price precio para la venta
     * @param idMenuDishSpecial
     * @param image
     */
    public DishSpecial(int idDishSpecial, int idMenuDishSpecial, String name, String description, int price, byte[] image) {
        this.idDishSpecial = idDishSpecial;
        this.idMenuDishSpecial = idMenuDishSpecial;
        this.name = name;
        this.description = description;
        this.price = price;
        this.image = image;
    }

    /**
     * Getter y setter
     * @return 
     */
    public int getIdMenuDishSpecial() {
        return idMenuDishSpecial;
    }

    public void setIdMenuDishSpecial(int idMenuDishSpecial) {
        this.idMenuDishSpecial = idMenuDishSpecial;
    }

    public int getIdDishSpecial() {
        return idDishSpecial;
    }

    public void setIdDishSpecial(int idDishSpecial) {
        this.idDishSpecial = idDishSpecial;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
    
    public int getRestaurantId() {
        return this.restaurantId;
    }
    
    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }
}