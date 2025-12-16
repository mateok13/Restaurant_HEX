package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.PortionGatewayIntPort;
import co.unicauca.hexagonal.domain.models.PortionDay;
import co.unicauca.hexagonal.domain.repositorys.IPortionRepository;

/**
 *
 * @author fallen
 */
public class PortionGatewayImplAdapter implements PortionGatewayIntPort {
    
    private IPortionRepository portionRepository;

    public PortionGatewayImplAdapter(IPortionRepository portionRepository) {
        this.portionRepository = portionRepository;
    }

    @Override
    public PortionDay savePortionDay(PortionDay portion, int idRestaurant) {
        return this.portionRepository.savePortionDay(portion, idRestaurant);
    }

    @Override
    public PortionDay updatePortionDay(PortionDay portion, int idPortionDay) {
        return this.portionRepository.updatePortionDay(portion, idPortionDay);
    }

    @Override
    public boolean deletePortionDay(int idPortionDay) {
        return this.portionRepository.deletePortionDay(idPortionDay);
    }   
}