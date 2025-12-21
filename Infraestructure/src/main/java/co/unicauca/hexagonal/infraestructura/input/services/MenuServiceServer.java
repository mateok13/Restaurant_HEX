package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.domain.caseuses.MenuCaseUseIntPort;
import co.unicauca.hexagonal.application.input.MenuCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.MenuDay;
import co.unicauca.hexagonal.domain.models.MenuSpecial;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.MenuGatewayImplAdapter;
import com.google.gson.reflect.TypeToken;
import java.awt.Component;
import java.util.List;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class MenuServiceServer implements IProcessService {
    
    private final MenuCaseUseIntPort menuCaseUseIntPort;

    public MenuServiceServer() {
        var menuRepository = FactoryRepository.getInstance().getMenuRepository();
        var menuGatewayIntPort = new MenuGatewayImplAdapter(menuRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.menuCaseUseIntPort = new MenuCaseUseAdapter(menuGatewayIntPort, manageResultIntPort);
    }

    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("menu");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<MenuDay>) convertJsonToDTo(requestJson, new TypeToken<Protocol<MenuDay>>(){}.getType());
        System.out.println("Process request before called service " + requestJson);
        List<MenuDay> responseDto = null;
        List<MenuSpecial> responseDtoSpecialList = null;
        if (requestDto.getAction().equals("GET") && requestDto.getPayload().getDayOfWeek() != null && requestDto.getPayload().getTypeMenu().equals("MenuDay")) {
            responseDto = this.menuCaseUseIntPort.getMenuByDay(requestDto.getPayload().getIdRestaurant(), requestDto.getPayload().getDayOfWeek());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getDayOfWeek() == null && requestDto.getPayload().getTypeMenu().equals("MenuDay")) {
            responseDto = this.menuCaseUseIntPort.getMenuAllDay(requestDto.getPayload().getIdRestaurant());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getTypeMenu().equals("MenuSpecial")) {
            responseDtoSpecialList = this.menuCaseUseIntPort.getMenuBySpecial(requestDto.getPayload().getIdRestaurant());
        }
        
        var responseJson = responseDto != null || responseDtoSpecialList != null 
                ? convertDtoToJson(responseDtoSpecialList == null
                        ? responseDto
                        : responseDtoSpecialList) 
                : null;
        
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}