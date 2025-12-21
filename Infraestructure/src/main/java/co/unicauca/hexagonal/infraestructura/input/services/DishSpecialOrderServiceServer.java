package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.domain.caseuses.OrderCaseUseIntPort;
import co.unicauca.hexagonal.application.input.OrderCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.DishSpecialOrder;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.OrderGatewayImplAdapter;
import com.google.gson.reflect.TypeToken;
import java.awt.Component;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;

/**
 *
 * @author fallen
 */
public class DishSpecialOrderServiceServer implements IProcessService {
    
    private final OrderCaseUseIntPort orderCaseUseIntPort;
    
    public DishSpecialOrderServiceServer() {
        var orderRepository = FactoryRepository.getInstance().getOrderRepository();
        var OrderGatewayIntPort = new OrderGatewayImplAdapter(orderRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.orderCaseUseIntPort = new OrderCaseUseAdapter(OrderGatewayIntPort, manageResultIntPort);
    }

    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("dishSpecialOrder");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<DishSpecialOrder>) convertJsonToDTo(requestJson, new TypeToken<Protocol<DishSpecialOrder>>(){}.getType());
        System.out.println("Process request before called service " + requestJson);
        
        DishSpecialOrder responseDto = null;
        
        if (requestDto.getAction().equals("POST")) {
            responseDto = this.orderCaseUseIntPort.saveDishSpecialOrder(requestDto.getPayload());
        } else if (requestDto.getAction().equals("PUT")) {
            responseDto = this.orderCaseUseIntPort.updateDishSpecialOrder(requestDto.getPayload(), requestDto.getPayload().getIdDishSpecialOrder());
        } else if (requestDto.getAction().equals("DELETE")) {
            responseDto = this.orderCaseUseIntPort.deleteDishSpecialOrder(requestDto.getPayload().getIdDishSpecialOrder()) 
                    ? new DishSpecialOrder()
                    : null;
        }
        
        var responseJson = convertDtoToJson(responseDto);
        
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}
