package co.unicauca.hexagonal.domain.caseuses;

import co.unicauca.hexagonal.application.input.PortionCaseUseIntPort;
import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import co.unicauca.hexagonal.application.output.PortionGatewayIntPort;
import co.unicauca.hexagonal.domain.models.PortionDay;

/**
 *
 * @author fallen
 */
public class PortionCaseUseAdapter implements PortionCaseUseIntPort {
    
    private PortionGatewayIntPort portionGatewayIntPort;
    
    private ManageResultIntPort manageResultIntPort;

    public PortionCaseUseAdapter(
            PortionGatewayIntPort portionGatewayIntPort, 
            ManageResultIntPort manageResultIntPort
    ) {
        this.portionGatewayIntPort = portionGatewayIntPort;
        this.manageResultIntPort = manageResultIntPort;
    }

    @Override
    public PortionDay savePortionDay(PortionDay portion, int idRestaurant) {
        PortionDay portionDaySaved = this.portionGatewayIntPort.savePortionDay(portion, idRestaurant);
        if (portionDaySaved == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo guardar la porcion del dia, intentalo nuevamente");
        }
        return portionDaySaved;
    }

    @Override
    public PortionDay updatePortionDay(PortionDay portion, int idPortionDay) {
        PortionDay portionDayUpdated = this.portionGatewayIntPort.updatePortionDay(portion, idPortionDay);
        if (portionDayUpdated == null) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo actualizar la porcion del dia, intentalo nuevamente");
        }
        return portionDayUpdated;
    }

    @Override
    public boolean deletePortionDay(int idPortionDay) {
        boolean isPortionDayDelete = this.portionGatewayIntPort.deletePortionDay(idPortionDay);
        if (!isPortionDayDelete) {
            this.manageResultIntPort.returnResultExceptionsSystem("No se pudo eliminar la porcion del dia, intentalo nuevamente");
        }
        return isPortionDayDelete;
    }
}