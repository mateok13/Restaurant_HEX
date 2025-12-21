package co.unicauca.hexagonal.domain.models;

/**
 * Representa las reciones que estan asociadas a un dia de la semana
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class PortionDay {
    
    /**
     * identificador de la raiz
     */
    private int idPortionDay;
    
    /**
     * tipo de racion, entrada, principio etc
     */
    private CategoryPortionEnum CategoryPortion;
    
    /**
     * costo de la racion
     */
    private int price;
    
    /**
     * nombre de la racion
     */
    private String name;

    /**
     * imagen de la racion en bytes
     */
    private byte [] image;
    
    /**
     * identificador del emnu al que esta asociada
     */
    private int idMenuDay;
    
    private int idRestaurant;

    /**
     * constructor por defecto
     */
    public PortionDay() { };
    
    /**
     * constructor parametrizado
     * @param idPortionDay identificador de la racion
     * @param CategoryPortion tipo de racion
     * @param price costo de la porcion
     * @param name nombre de la racion
     * @param image imagen que representa la racion
     * @param idMenuDay identificador del menu al que esta asociada
     */
    public PortionDay(int idPortionDay, CategoryPortionEnum CategoryPortion, int price, String name, byte [] image, int idMenuDay, int idRestaurant) {
        this.idPortionDay = idPortionDay;
        this.CategoryPortion = CategoryPortion;
        this.price = price;
        this.name = name;
        this.image = image;
        this.idMenuDay = idMenuDay;
        this.idRestaurant = idRestaurant;
    }
    
    /**
     * Getter y setter
     * @return 
     */
    public int getIdPortionDay() {
        return idPortionDay;
    }

    public void setIdPortionDay(int idPortionDay) {
        this.idPortionDay = idPortionDay;
    }

    public CategoryPortionEnum getCategoryPortion() {
        return CategoryPortion;
    }

    public void setCategoryPortion(CategoryPortionEnum categoryPortion) {
        this.CategoryPortion = categoryPortion;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIdMenuDay() {
        return idMenuDay;
    }

    public void setIdMenuDay(int idMenuDay) {
        this.idMenuDay = idMenuDay;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
    
    public int getIdRestaurant() {
        return this.idRestaurant;
    }
    
    public void setIdRestaurant(int idRestaurant) {
        this.idRestaurant = idRestaurant;
    } 
}