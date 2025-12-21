package co.unicauca.hexagonal.infraestructura.output.services;

import co.unicauca.hexagonal.domain.models.PortionDay;
import co.unicauca.hexagonal.infraestructure.input.common.ManageAccessSocket;
import co.unicauca.hexagonal.infraestructure.output.common.Protocol;
import com.google.gson.reflect.TypeToken;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertDtoToJson;
import static co.unicauca.hexagonal.infraestructure.output.common.Utility.convertJsonToDTo;

/**
 *
 * @author fallen
 */
public class PortionService extends ManageAccessSocket {

    public PortionDay savePortionDay(PortionDay portion, int idRestaurant) {
        PortionDay portionDaySaved = null;
        portion.setIdRestaurant(idRestaurant);
        var protocolRequest = new Protocol<PortionDay>();
        protocolRequest.setAction("POST");
        protocolRequest.setResource("portion");
        protocolRequest.setPayload(portion);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<PortionDay>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        portionDaySaved = convertJsonToDTo(responseJson, PortionDay.class);
        return portionDaySaved;
    }

    public PortionDay updatePortionDay(PortionDay portion, int idPortionDay) {
        PortionDay portionDayUpdated = null;
        portion.setIdPortionDay(idPortionDay);
        var protocolRequest = new Protocol<PortionDay>();
        protocolRequest.setAction("PUT");
        protocolRequest.setResource("portion");
        protocolRequest.setPayload(portion);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<PortionDay>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        portionDayUpdated = convertJsonToDTo(responseJson, PortionDay.class);
        return portionDayUpdated;
    }

    public boolean deletePortionDay(int idPortionDay) {
        boolean isDeletePortionDay = false;
        var portion = new PortionDay();
        portion.setIdPortionDay(idPortionDay);
        var protocolRequest = new Protocol<PortionDay>();
        protocolRequest.setAction("DELETE");
        protocolRequest.setResource("portion");
        protocolRequest.setPayload(portion);
        
        var requestJson = convertDtoToJson(protocolRequest, new TypeToken<Protocol<PortionDay>>(){}.getType());
        var responseJson = this.procesarConexion(requestJson);
        
        isDeletePortionDay = responseJson != null ? true : isDeletePortionDay;
        return isDeletePortionDay;
    }
}