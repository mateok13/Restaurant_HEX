package co.unicauca.hexagonal.domain.models;

/**
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class CartShop{
    private int idCartShop;
    private String name;
    private int price;
    private int quantity;
    
    public CartShop(){}
    
    public CartShop(int idCartShop, String name, int price, int quantity) {
        this.idCartShop = idCartShop;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    
    public int getIdCartShop() {
        return idCartShop;
    }

    public void setIdCartShop(int idCartShop) {
        this.idCartShop = idCartShop;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    } 
}