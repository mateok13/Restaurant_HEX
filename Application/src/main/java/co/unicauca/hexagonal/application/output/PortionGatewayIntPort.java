package co.unicauca.hexagonal.application.output;

import co.unicauca.hexagonal.domain.models.PortionDay;

/**
 *
 * @author fallen
 */
public interface PortionGatewayIntPort {
    public PortionDay savePortionDay(PortionDay portion, int idRestaurant);
    public PortionDay updatePortionDay(PortionDay portion, int idPortionDay);
    public boolean deletePortionDay(int idPortionDay);
}