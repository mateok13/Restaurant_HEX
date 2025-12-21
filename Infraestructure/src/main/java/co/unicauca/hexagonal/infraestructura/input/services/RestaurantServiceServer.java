package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.domain.caseuses.RestaurantCaseUseIntPort;
import co.unicauca.hexagonal.application.input.RestaurantCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.Restaurant;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.RestauranteGatewayImplAdapter;
import java.awt.Component;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class RestaurantServiceServer implements IProcessService {
    
    private final RestaurantCaseUseIntPort restaurantService;
    
    public RestaurantServiceServer() {
        var restauranteRepository = FactoryRepository.getInstance().getRestaurantRepository();
        var restaurantGatewayIntPort = new RestauranteGatewayImplAdapter(restauranteRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.restaurantService = new RestaurantCaseUseAdapter(restaurantGatewayIntPort, manageResultIntPort);
    }
    
    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("restaurant");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<Restaurant>) convertJsonToDTo(requestJson, new TypeToken<Protocol<Restaurant>>(){}.getType());
        //saca de request la persona que ha hecho la solicitud, en nuestro caso administrador o comprador
        System.out.println("Process request before called service " + requestJson);
        
        Restaurant responseDto = null;
        List<Restaurant> responseListDto = null;
        if (requestDto.getAction().equals("GET") && requestDto.getPayload() == null) {
            responseListDto = this.restaurantService.getAllRestaurants();
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getIdRestaurant() != 0) {
            responseDto = this.restaurantService.getRestaurant(requestDto.getPayload().getIdRestaurant());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getIdClient() != 0) {
            responseListDto = this.restaurantService.getRestaurantsByClient(requestDto.getPayload().getIdClient());
        } else if (requestDto.getAction().equals("POST")) {
            responseDto = this.restaurantService.saveRestaurant(requestDto.getPayload());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getCode() != null) {
            responseListDto = this.restaurantService.getRestaurantByType(requestDto.getPayload().getCode());
        }
        
        var responseJson = convertDtoToJson(responseListDto == null 
                ? responseDto 
                : responseListDto
        );
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}