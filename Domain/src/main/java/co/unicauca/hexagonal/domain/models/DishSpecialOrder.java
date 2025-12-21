package co.unicauca.hexagonal.domain.models;

/**
 * Representa un pedido especial
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class DishSpecialOrder {
    
    /**
     * identificador del palto especial
     */
    private int idDishSpecialOrder;
    
    /**
     * identificador del pedido
     */
    private int idOrder;
    
    /**
     * identificador del plato pedido
     */
    private int idDishSpecial;
    
    /**
     * cantidad
     */
    private int quantity;
    
    /**
     * Constructor por Defecto
     */
    public DishSpecialOrder() {}
    
    /**
     * Constructor Parametrizado
     * @param idDishSpecialOrder
     * @param idOrder
     * @param idDishSpecial
     * @param quantity
     */
    public DishSpecialOrder(int idDishSpecialOrder, int idOrder, int idDishSpecial, int quantity) {
        this.idDishSpecialOrder = idDishSpecialOrder;
        this.idOrder = idOrder;
        this.idDishSpecial = idDishSpecial;
        this.quantity = quantity;
    }
    
    /**
     * COnstructor Parametrizado
     * @param idOrder
     * @param idDishSpecial
     * @param quantity 
     */
    public DishSpecialOrder(int idOrder, int idDishSpecial, int quantity) {
        this.idOrder = idOrder;
        this.idDishSpecial = idDishSpecial;
        this.quantity = quantity;
    }
    
    /**
     * Getter y setter
     * @return 
     */    
    public int getIdDishSpecialOrder() {
        return idDishSpecialOrder;
    }

    public void setIdDishSpecialOrder(int idDishSpecialOrder) {
        this.idDishSpecialOrder = idDishSpecialOrder;
    }

    public int getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(int idOrder) {
        this.idOrder = idOrder;
    }

    public int getIdDishSpecial() {
        return idDishSpecial;
    }

    public void setIdDishSpecial(int idDishSpecial) {
        this.idDishSpecial = idDishSpecial;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}