package co.unicauca.hexagonal.domain.models;

/**
 * Representa el historial del pedido
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class HistoryOrder {
    
    /**
     * identificador del pedido
     */
    private int idOrder;
    
    /**
     * nombre del pedido
     */
    private String name;
    
    /**
     * fecha en la que fue creado el pedido
     */
    private String dateCreated;
    
    /**
     * fecha en la que es pagado el pedido
     */
    private String datePayed;
    
    /**
     * constructor por defecto
     */
    public HistoryOrder() {}
    
    /**
     * constructor parametrizado
     * @param idOrder identificador
     * @param name 
     * @param dateCreated fecha en la que se crea el pedido
     * @param datePayed fecha en la que se paga
     */
    public HistoryOrder(int idOrder, String name, String dateCreated, String datePayed) {
        this.idOrder = idOrder;
        this.name = name;
        this.dateCreated = dateCreated;
        this.datePayed = datePayed;
    }

    /**
     * Getter y Setter
     * @return 
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getDatePayed() {
        return datePayed;
    }

    public void setDatePayed(String datePayed) {
        this.datePayed = datePayed;
    }

    public int getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(int idOrder) {
        this.idOrder = idOrder;
    }  
}