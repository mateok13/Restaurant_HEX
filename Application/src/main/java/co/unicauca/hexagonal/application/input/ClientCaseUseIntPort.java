package co.unicauca.hexagonal.application.input;

import co.unicauca.hexagonal.domain.models.Client;

/**
 *
 * @author fallen
 */
public interface ClientCaseUseIntPort {
    public Client saveClient(Client client);
    public Client loginClient(Client client);
}