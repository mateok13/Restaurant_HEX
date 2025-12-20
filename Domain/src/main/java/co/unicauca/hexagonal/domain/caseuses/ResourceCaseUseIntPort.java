package co.unicauca.hexagonal.domain.caseuses;

/**
 *
 * @author fallen
 */
public interface ResourceCaseUseIntPort {
    public byte[] getResource(String pathResource);
}