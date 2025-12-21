package co.unicauca.hexagonal.domain.models;

import java.time.LocalDateTime;

/**
 * Representa el pediado realizado por un cliente
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class Order {
    
    /**
     * identificador del padido
     */
    private int idOrder;
    
    /**
     * identificador del cliente
     */
    private int idClient;
    
    /**
     * identificador del restaurante
     */
    private int idRestaurant;
    
    /**
     * estado del pedido
     */
    private StatusOrderEnum statusOrder;
    
    /**
     * fecha de creacion del pedido
     */
    private LocalDateTime dateCreated;
    
    /**
     * fecha de pado del pedido
     */
    private LocalDateTime datePayed;
    
    private String typeOrder;
    
    /**
     * constructor por defecto
     */
    public Order() {}
    
    /**
     * constructor parametrizado pedido
     * @param idOrder identificador del pedido
     * @param idClient identificador del cliente
     * @param idRestaurant identificador del restaurante
     * @param statusOrder estado del pedido
     * @param dateCreated fecha de cracion
     * @param datePayed fecha de pago
     */
    public Order(int idOrder, int idClient, int idRestaurant, StatusOrderEnum statusOrder, LocalDateTime dateCreated, LocalDateTime datePayed) {
        this.idOrder = idOrder;
        this.idClient = idClient;
        this.idRestaurant = idRestaurant;
        this.statusOrder = statusOrder;
        this.dateCreated = dateCreated;
        this.datePayed = datePayed;
        this.typeOrder = null;
    }
    
    /**
     * constructor parametrizado para cliente y restaurante
     * @param idClient identificador del cliente
     * @param idRestaurant identificador del restaurante
     */
    public Order(int idClient, int idRestaurant) {
        this.idClient = idClient;
        this.idRestaurant = idRestaurant;
        this.dateCreated = null;
        this.datePayed = null;
    }
    
    /**
     * Constructor Parametrizado
     * @param idOrder
     * @param idClient
     * @param idRestaurant 
     */
    public Order(int idOrder, int idClient, int idRestaurant) {
        this.idOrder = idOrder;
        this.idClient = idClient;
        this.idRestaurant = idRestaurant;
        this.dateCreated = null;
        this.datePayed = null;
    }

    /**
     * Getter y setter
     * @return 
     */
    public int getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(int idOrder) {
        this.idOrder = idOrder;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

    public int getIdRestaurant() {
        return idRestaurant;
    }

    public void setIdRestaurant(int idRestaurant) {
        this.idRestaurant = idRestaurant;
    }

    public StatusOrderEnum getStatusOrder() {
        return statusOrder;
    }

    public void setStatusOrder(StatusOrderEnum statusOrder) {
        this.statusOrder = statusOrder;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public LocalDateTime getDatePayed() {
        return datePayed;
    }

    public void setDatePayed(LocalDateTime datePayed) {
        this.datePayed = datePayed;
    }  
    
    public String getTypeOrder() {
        return this.typeOrder;
    }
    
    public void setTypeOrder(String typeOrder) {
        this.typeOrder = typeOrder;
    }
}