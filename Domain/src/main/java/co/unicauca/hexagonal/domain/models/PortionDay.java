package co.unicauca.hexagonal.domain.models;

/**
 * Representa las reciones que estan asociadas a un dia de la semana
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class PortionDay {
    
    /**
     * identificador de la raiz
     */
    private int racId;
    
    /**
     * tipo de racion, entrada, principio etc
     */
    private CategoryPortionEnum tipo;
    
    /**
     * costo de la racion
     */
    private int precio;
    
    /**
     * nombre de la racion
     */
    private String nombre;

    /**
     * imagen de la racion en bytes
     */
    private byte [] imagen;
    
    /**
     * identificador del emnu al que esta asociada
     */
    private int menuId;
    
    private int resId;

    /**
     * constructor por defecto
     */
    public PortionDay() { };
    /**
     * constructor parametrizado
     * @param racId identificador de la racion
     * @param tipo tipo de racion
     * @param precio costo de la porcion
     * @param nombre nombre de la racion
     * @param imagen imagen que representa la racion
     * @param menuId identificador del menu al que esta asociada
     */
    public PortionDay(int racId, CategoryPortionEnum tipo, int precio, String nombre, byte [] imagen, int menuId, int resId) {
        this.racId = racId;
        this.tipo = tipo;
        this.precio = precio;
        this.nombre = nombre;
        this.imagen = imagen;
        this.menuId = menuId;
        this.resId = resId;
    }
    
    /**
     * Getter y setter
     * @return 
     */
    public int getRacId() {
        return racId;
    }

    public void setRacId(int racId) {
        this.racId = racId;
    }

    public CategoryPortionEnum getTipo() {
        return tipo;
    }

    public void setTipo(CategoryPortionEnum tipo) {
        this.tipo = tipo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public byte[] getImagen() {
        return imagen;
    }

    public void setImagen(byte[] imagen) {
        this.imagen = imagen;
    }
    
    public int getRestId() {
        return this.resId;
    }
    
    public void setRestId(int resId) {
        this.resId = resId;
    } 
}