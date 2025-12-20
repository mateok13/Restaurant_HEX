package co.unicauca.hexagonal.domain.caseuses;

import co.unicauca.hexagonal.domain.models.Client;

/**
 *
 * @author fallen
 */
public interface ClientCaseUseIntPort {
    public Client saveClient(Client client);
    public Client loginClient(Client client);
}