package co.unicauca.hexagonal.infraestructura.input.services;

/**
 *
 * @author fallen
 */
public interface IProcessService {
    public boolean CanProcess(String resource);
    public String processRequest(String requestJson);
}