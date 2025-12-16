package co.unicauca.hexagonal.infraestructure.output.common;

/**
 * Parametro.
 * Lo usa la clase Protocol
 * @author Edynson, Jhonfer, Mateo, Camilo, James
 */
public class Parameter {
    private String name;
    private String value;

    public Parameter(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public Parameter() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
