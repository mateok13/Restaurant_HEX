package co.unicauca.hexagonal.domain.caseuses;

import co.unicauca.hexagonal.domain.models.DishSpecial;
import co.unicauca.hexagonal.application.input.DishSpecialCaseUseIntPort;
import co.unicauca.hexagonal.application.output.DishSpecialGatewayIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;

/**
 *
 * @author fallen
 */
public class DishSpecialCaseUseAdapter implements DishSpecialCaseUseIntPort {
    
    private DishSpecialGatewayIntPort dishSpecialGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;

    public DishSpecialCaseUseAdapter(
            DishSpecialGatewayIntPort dishSpecialGatewayIntPort, 
            ManageResultIntPort manageResultIntPort
    ) {
        this.dishSpecialGatewayIntPort = dishSpecialGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public DishSpecial getMenuSpecialByRestaurant(int idRestaurant) {
        DishSpecial menuSpecialFound = this.dishSpecialGatewayIntPort.getMenuSpecialByRestaurant(idRestaurant);
        if (menuSpecialFound == null) {
            this.manageResultIntPort.returnResultErrorNotFound("No hay un menu especial para este restaurante " + idRestaurant);
        }
        
        return menuSpecialFound;
    }

    @Override
    public DishSpecial saveDishSpecial(DishSpecial dishSpecial) {
        DishSpecial dishSpecialSaved = this.dishSpecialGatewayIntPort.saveDishSpecial(dishSpecial);
        if (dishSpecialSaved == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo guardar el plato especial");
        }
        
        return dishSpecialSaved;
    }

    @Override
    public DishSpecial updateDishSpecial(DishSpecial dishSpecial, int idDishSpecial) {
        DishSpecial dishSpecialUpdate = this.dishSpecialGatewayIntPort.updateDishSpecial(dishSpecial, idDishSpecial);
        if (dishSpecialUpdate == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo actualizar el plato especial");
        }
        return dishSpecialUpdate;
    }

    @Override
    public boolean deleteDishSpecial(int idDishSpecial) {
        boolean isDeleteDishSpecial = this.dishSpecialGatewayIntPort.deleteDishSpecial(idDishSpecial);
        if (!isDeleteDishSpecial) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo eleminar el plato especial, intente nuevamente");
        }
        return isDeleteDishSpecial;
    }
}