package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.domain.caseuses.PortionCaseUseIntPort;
import co.unicauca.hexagonal.application.input.PortionCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.PortionDay;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.PortionGatewayImplAdapter;
import com.google.gson.reflect.TypeToken;
import java.awt.Component;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class PortionServiceServer implements IProcessService {
    
    private final PortionCaseUseIntPort portionCaseUseIntPort;

    public PortionServiceServer() {
        var portionRepository = FactoryRepository.getInstance().getPortionRepository();
        var portionGatewayIntPort = new PortionGatewayImplAdapter(portionRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.portionCaseUseIntPort = new PortionCaseUseAdapter(portionGatewayIntPort, manageResultIntPort);
    }

    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("portion");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<PortionDay>) convertJsonToDTo(requestJson, new TypeToken<Protocol<PortionDay>>(){}.getType());
        System.out.println("Process request before called service " + requestJson);
        PortionDay responseDto = null;
        
        if (requestDto.getAction().equals("POST")) {
            responseDto = this.portionCaseUseIntPort.savePortionDay(requestDto.getPayload(), requestDto.getPayload().getIdRestaurant());
        } else if (requestDto.getAction().equals("PUT")) {
            responseDto = this.portionCaseUseIntPort.updatePortionDay(requestDto.getPayload(), requestDto.getPayload().getIdPortionDay());
        } else if (requestDto.getAction().equals("DELETE")) {
            responseDto = this.portionCaseUseIntPort.deletePortionDay(requestDto.getPayload().getIdPortionDay())
                    ? new PortionDay()
                    : null;
        }
        
        var responseJson = responseDto != null ? convertDtoToJson(responseDto) : null;
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}