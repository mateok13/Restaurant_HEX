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
    * @param idCliente identificador
    * @param nombre nombre del usuario
    * @param carrera direccion
    * @param calle direccion
    * @param tipo administrador o comprador
    * @param contrasenia una contrase�a para su cuenta
    * @param imagen imagen o foto que lo representa
    */
    public ClientCryptography(int idCliente, String nombre, int carrera, int calle, TypeClientEnum tipo, String contrasenia, byte[] imagen){
        try {
            clientCrypt = new Client(idCliente, encriptar(nombre), carrera, calle, tipo, encriptar(contrasenia), imagen);
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(ClientCryptography.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    /**
     * Constructor Parametrizado
     * @param nombre
     * @param carrera
     * @param calle
     * @param tipo
     * @param contrasenia
     * @param imagen 
     */
    public ClientCryptography(String nombre, int carrera, int calle, TypeClientEnum tipo, String contrasenia, byte[] imagen){
        try {
            clientCrypt = new Client(encriptar(nombre), carrera, calle, tipo, encriptar(contrasenia), imagen);
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(ClientCryptography.class.getName()).log(Level.SEVERE, null, ex);
        }
    } 
    /**
     * constructor parametrizado
     * @param nombre nombre se usuario
     * @param contrasenia contrase�a
     */
    public ClientCryptography(String nombre, String contrasenia){
        try {
            clientCrypt = new Client(encriptar(nombre), encriptar(contrasenia));
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(ClientCryptography.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void setNombre(String nombre) {
        try {
            clientCrypt.setNombre(encriptar(nombre));
        } catch (UnsupportedEncodingException ex) {
            System.getLogger(ClientCryptography.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    @Override
    public String getNombre() {
        return clientCrypt.getNombre();
    }

    @Override
    public void setContrasenia(String contrasenia) {
        try {
            clientCrypt.setContrasenia(encriptar(contrasenia));
        } catch (UnsupportedEncodingException ex) {
            System.getLogger(ClientCryptography.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public String getContrasenia() {
        return clientCrypt.getContrasenia();
    }

    @Override
    public void setTipo(TypeClientEnum tipo) {
        clientCrypt.setTipo(tipo);
    }
    
    @Override
    public TypeClientEnum getTipo() {
        return clientCrypt.getTipo();
    }
    
    @Override
    public void setCarrera(int carrera) {
        this.clientCrypt.setCarrera(carrera);
    }
    
    @Override
    public int getCarrera() {
        return clientCrypt.getCarrera();
    }
    
    @Override
    public void setCalle(int calle) {
        this.clientCrypt.setCalle(calle);
    }

    @Override
    public int getCalle() {
        return clientCrypt.getCalle();
    }
        
    @Override
    public void setImagen(byte[] imagen) {
        this.clientCrypt.setImagen(imagen);
    }
    
    @Override
    public byte[] getImagen() {
        return clientCrypt.getImagen();
    }
    
    private String encriptar(String s) throws UnsupportedEncodingException{
        return Base64.getEncoder().encodeToString(s.getBytes());
    }
}
