package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.domain.caseuses.DishSpecialCaseUseIntPort;
import co.unicauca.hexagonal.application.input.DishSpecialCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.DishSpecial;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.DishSpecialGatewayImplAdapter;
import com.google.gson.reflect.TypeToken;
import java.awt.Component;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class DishSpecialServiceServer implements IProcessService {
    
    private final DishSpecialCaseUseIntPort dishSpecialCaseUseIntPort;

    public DishSpecialServiceServer() {
        var dishSpecialrepository = FactoryRepository.getInstance().getDishSpecialRepository();
        var dishSpecialGateway = new DishSpecialGatewayImplAdapter(dishSpecialrepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.dishSpecialCaseUseIntPort = new DishSpecialCaseUseAdapter(dishSpecialGateway, manageResultIntPort);
    }
    

    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("dishSpecial");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<DishSpecial>) convertJsonToDTo(requestJson, new TypeToken<Protocol<DishSpecial>>(){}.getType());
        System.out.println("Process request before called service " + requestJson);
        DishSpecial responseDto = null;
        if (requestDto.getAction().equals("POST")) {
            responseDto = this.dishSpecialCaseUseIntPort.saveDishSpecial(requestDto.getPayload());
        } else if (requestDto.getAction().equals("PUT")) {
            responseDto = this.dishSpecialCaseUseIntPort.updateDishSpecial(requestDto.getPayload(), requestDto.getPayload().getIdMenuDishSpecial());
        } else if (requestDto.getAction().equals("DELETE")) {
            responseDto = this.dishSpecialCaseUseIntPort.deleteDishSpecial(requestDto.getPayload().getIdMenuDishSpecial()) ? new DishSpecial() : null;
        } else if (requestDto.getAction().equals("GET")) {
            responseDto = this.dishSpecialCaseUseIntPort.getMenuSpecialByRestaurant(requestDto.getPayload().getRestaurantId());
        }
        
        var responseJson = responseDto != null 
                ? convertDtoToJson(responseDto)
                : null;
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}