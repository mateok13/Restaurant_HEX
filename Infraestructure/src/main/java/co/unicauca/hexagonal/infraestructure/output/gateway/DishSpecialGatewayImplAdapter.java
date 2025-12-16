package co.unicauca.hexagonal.infraestructure.output.gateway;

import co.unicauca.hexagonal.application.output.DishSpecialGatewayIntPort;
import co.unicauca.hexagonal.domain.models.DishSpecial;
import co.unicauca.hexagonal.domain.repositorys.IDishSpecialRepository;

/**
 *
 * @author fallen
 */
public class DishSpecialGatewayImplAdapter implements DishSpecialGatewayIntPort {
    
    private final IDishSpecialRepository dishSpecialRepository;
    
    public DishSpecialGatewayImplAdapter(IDishSpecialRepository dishSpecialRepository) {
        this.dishSpecialRepository = dishSpecialRepository;
    }
    
    @Override
    public DishSpecial getMenuSpecialByRestaurant(int idRestaurant) {
        return this.dishSpecialRepository.getMenuSpecialByRestaurant(idRestaurant);
    }

    @Override
    public DishSpecial saveDishSpecial(DishSpecial dishSpecial) {
        return this.dishSpecialRepository.saveDishSpecial(dishSpecial);
    }

    @Override
    public DishSpecial updateDishSpecial(DishSpecial dishSpecial, int idDishSpecial) {
        return this.dishSpecialRepository.updateDishSpecial(dishSpecial, idDishSpecial);
    }

    @Override
    public boolean deleteDishSpecial(int idDishSpecial) {
        return this.dishSpecialRepository.deleteDishSpecial(idDishSpecial);
    }
}