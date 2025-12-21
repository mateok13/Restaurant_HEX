package co.unicauca.hexagonal.domain.models;

/**
 * Envio
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class Delivery {

    /**
     * precio de envio
     */
    private double price;
    
    /**
     * distacia
     */
    private double distance;
    
    /**
     * codigo de agrupacion 
     */
    private String restaurantCode;
    
    /**
     * Constructor Parametrizado
     * @param price
     * @param distance
     * @param restaurantCode 
     */
    public Delivery(double price, double distance, String restaurantCode) {
        this.price = price;
        this.distance = distance;
        this.restaurantCode = restaurantCode;
    }
    
    /**
     * Getter y setter
     * @return 
     */
    public double getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public String getRestaurantCode() {
        return restaurantCode;
    }

    public void setRestaurantCode(String restaurantCode) {
        this.restaurantCode = restaurantCode;
    } 
}