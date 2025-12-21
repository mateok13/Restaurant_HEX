package co.unicauca.hexagonal.infraestructura.input.services;

import co.unicauca.hexagonal.domain.caseuses.OrderCaseUseIntPort;
import co.unicauca.hexagonal.application.input.OrderCaseUseAdapter;
import co.unicauca.hexagonal.domain.models.Order;
import co.unicauca.hexagonal.infraestructure.input.common.FactoryRepository;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import co.unicauca.hexagonal.infraestructure.output.formatter.ManageResultImplAdapter;
import co.unicauca.hexagonal.infraestructure.output.gateway.OrderGatewayImplAdapter;
import com.google.gson.reflect.TypeToken;
import java.awt.Component;
import java.util.List;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class OrderServiceServer implements IProcessService {
    
    private final OrderCaseUseIntPort orderCaseUseIntPort;

    public OrderServiceServer() {
        var orderRepository = FactoryRepository.getInstance().getOrderRepository();
        var OrderGatewayIntPort = new OrderGatewayImplAdapter(orderRepository);
        var manageResultIntPort = new ManageResultImplAdapter(new Component() {});
        this.orderCaseUseIntPort = new OrderCaseUseAdapter(OrderGatewayIntPort, manageResultIntPort);
    }

    @Override
    public boolean CanProcess(String resource) {
        return resource.equals("order");
    }

    @Override
    public String processRequest(String requestJson) {
        var requestDto = (Protocol<Order>) convertJsonToDTo(requestJson, new TypeToken<Protocol<Order>>(){}.getType());
        System.out.println("Process request before called service " + requestJson);
        
        Order responseDto = null;
        List<Order> responseListDto = null;
        var priceValue = 0;
        
        if (requestDto.getAction().equals("POST") && requestDto.getPayload().getIdOrder() == 0) {
            responseDto = this.orderCaseUseIntPort.saveOrder(requestDto.getPayload());
        } else if (requestDto.getAction().equals("POST")) {
            responseDto = this.orderCaseUseIntPort.updateOrder(
                    requestDto.getPayload(), 
                    requestDto.getPayload().getIdOrder()
            );
        } else if (requestDto.getAction().equals("DELETE")) {
            responseDto = this.orderCaseUseIntPort.deleteOrder(requestDto.getPayload().getIdOrder())
                    ? new Order()
                    : null;
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getIdRestaurant() != 0) {
            responseListDto = this.orderCaseUseIntPort.getOrderByRestaurante(requestDto.getPayload().getIdRestaurant());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getIdClient() != 0 && requestDto.getPayload().getStatusOrder() != null) {
            responseListDto = this.orderCaseUseIntPort.getHistoryOrder(
                    requestDto.getPayload().getIdClient(), 
                    requestDto.getPayload().getStatusOrder()
            );
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getTypeOrder().equals("priceDomicilieOrder")) {
            priceValue = this.orderCaseUseIntPort.getPriceDomicilieOrder(requestDto.getPayload().getIdClient(), requestDto.getPayload().getIdOrder());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getTypeOrder().equals("restaurantTaxOrder")) {
            priceValue = this.orderCaseUseIntPort.getPriceDomicilieOrder(requestDto.getPayload().getIdClient(), requestDto.getPayload().getIdOrder());
        } else if (requestDto.getAction().equals("GET") && requestDto.getPayload().getTypeOrder().equals("sumAllOrder")) {
            priceValue = this.orderCaseUseIntPort.getSumAllOrder(requestDto.getPayload().getIdClient(), requestDto.getPayload().getIdOrder());
        }
        
        var responseJson = responseDto != null 
                || responseListDto != null 
                ? convertDtoToJson(responseListDto == null 
                    ? responseDto
                    : responseListDto) 
                : priceValue != 0 
                ? convertDtoToJson(priceValue)
                : null;
        
        System.out.println("Process request after called service " + responseJson);
        return responseJson;
    }
}