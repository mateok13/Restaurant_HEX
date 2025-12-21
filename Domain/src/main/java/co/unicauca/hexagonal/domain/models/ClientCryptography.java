package co.unicauca.hexagonal.domain.models;

import java.io.UnsupportedEncodingException;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Implementa Patrón Decorator
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class ClientCryptography extends Client {
    private Client clientCrypt;
    
    /**
     * constructor por defecto
     */
    public ClientCryptography() {
        this.clientCrypt = new Client();
    };
    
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
    public ClientCryptography(int idClient, String name, int race, int street, TypeClientEnum typeClient, String password, byte[] image){
        try {
            clientCrypt = new Client(idClient, encriptar(name), race, street, typeClient, encriptar(password), image);
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(ClientCryptography.class.getName()).log(Level.SEVERE, null, ex);
        }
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
    public ClientCryptography(String name, int race, int street, TypeClientEnum typeClient, String password, byte[] image){
        try {
            clientCrypt = new Client(encriptar(name), race, street, typeClient, encriptar(password), image);
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(ClientCryptography.class.getName()).log(Level.SEVERE, null, ex);
        }
    } 
    /**
     * constructor parametrizado
     * @param name nombre se usuario
     * @param password contrase�a
     */
    public ClientCryptography(String name, String password){
        try {
            clientCrypt = new Client(encriptar(name), encriptar(password));
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(ClientCryptography.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void setName(String name) {
        try {
            clientCrypt.setName(encriptar(name));
        } catch (UnsupportedEncodingException ex) {
            System.getLogger(ClientCryptography.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    @Override
    public String getName() {
        return clientCrypt.getName();
    }

    @Override
    public void setPassword(String password) {
        try {
            clientCrypt.setPassword(encriptar(password));
        } catch (UnsupportedEncodingException ex) {
            System.getLogger(ClientCryptography.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public String getPassword() {
        return clientCrypt.getPassword();
    }

    @Override
    public void setTypeClient(TypeClientEnum typeClient) {
        clientCrypt.setTypeClient(typeClient);
    }
    
    @Override
    public TypeClientEnum getTypeClient() {
        return clientCrypt.getTypeClient();
    }
    
    @Override
    public void setRace(int race) {
        this.clientCrypt.setRace(race);
    }
    
    @Override
    public int getRace() {
        return clientCrypt.getRace();
    }
    
    @Override
    public void setStreet(int street) {
        this.clientCrypt.setStreet(street);
    }

    @Override
    public int getStreet() {
        return clientCrypt.getStreet();
    }
        
    @Override
    public void setImage(byte[] image) {
        this.clientCrypt.setImage(image);
    }
    
    @Override
    public byte[] getImage() {
        return clientCrypt.getImage();
    }
    
    private String encriptar(String chain) throws UnsupportedEncodingException{
        return Base64.getEncoder().encodeToString(chain.getBytes());
    }
}
