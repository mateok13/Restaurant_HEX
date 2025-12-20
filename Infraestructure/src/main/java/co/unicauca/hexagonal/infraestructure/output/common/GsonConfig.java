package co.unicauca.hexagonal.infraestructure.output.common;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author fallen
 */
public class GsonConfig {
    private static Gson instance;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    
    private GsonConfig() {
    }
    
    public static Gson getInstance() {
        if (instance == null) {
            instance = createGson();
        }
        return instance;
    }
    
    private static Gson createGson() {
        return new GsonBuilder()
            // Adaptador para LocalDateTime
            .registerTypeAdapter(LocalDateTime.class, 
                (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) -> 
                    context.serialize(src.format(FORMATTER))
            )
            .registerTypeAdapter(LocalDateTime.class,
                (JsonDeserializer<LocalDateTime>) (json, typeOfT, context) ->
                    LocalDateTime.parse(json.getAsString(), FORMATTER)
            )
            // Adaptador para LocalDate si lo usas
            .registerTypeAdapter(java.time.LocalDate.class,
                (JsonSerializer<java.time.LocalDate>) (src, typeOfSrc, context) ->
                    context.serialize(src.format(DateTimeFormatter.ISO_LOCAL_DATE))
            )
            .registerTypeAdapter(java.time.LocalDate.class,
                (JsonDeserializer<java.time.LocalDate>) (json, typeOfT, context) ->
                    java.time.LocalDate.parse(json.getAsString(), DateTimeFormatter.ISO_LOCAL_DATE)
            )
            // Configuraciones adicionales
            .create();
    }
}
