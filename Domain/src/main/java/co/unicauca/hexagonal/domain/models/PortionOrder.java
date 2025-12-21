package co.unicauca.hexagonal.domain.models;

/**
 * Representa un pedido de racion
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class PortionOrder {
    
    /**
     * identificador de la ración pedido
     */
    private int idPortionDayOrder;
    
    /**
     * Identificador del pedido
     */
    private int idOrder;
    
    /**
     * identificador de la racion
     */
    private int idPortionDay;
    
    /**
     * cantidad
     */
    private int quantity;
    
    /**
    * constructor por defecto
    */
    public PortionOrder() {}
    
    /**
     * constructor por parametrizado
     * @param idPortionDayOrder identificador 
     * @param idOrder identificador
     * @param IdPortionDay identificador de la racion
     * @param quantity cantidad del pedido
     */
    public PortionOrder(int idPortionDayOrder, int idOrder, int IdPortionDay, int quantity) {
        this.idPortionDayOrder = idPortionDayOrder;
        this.idOrder = idOrder;
        this.idPortionDay = IdPortionDay;
        this.quantity = quantity;
    }
    
    /**
     * constructor parametrizado
     * @param idOrder  identificador del pedido
     * @param idPortionDay identificador de la racion
     * @param quantity  cantidad del pedido
     */
    public PortionOrder(int idOrder, int idPortionDay, int quantity) {
        this.idOrder = idOrder;
        this.idPortionDay = idPortionDay;
        this.quantity = quantity;
    }

    /**
     * Getter y setter
     * @return 
     */
    public int getIdPortionDayOrder() {
        return idPortionDayOrder;
    }

    public void setIdPortionDayOrder(int idPortionDayOrder) {
        this.idPortionDayOrder = idPortionDayOrder;
    }

    public int getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(int idOrder) {
        this.idOrder = idOrder;
    }

    public int getIdPortionDay() {
        return idPortionDay;
    }

    public void setIdPortionDay(int idPortionDay) {
        this.idPortionDay = idPortionDay;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }   
}