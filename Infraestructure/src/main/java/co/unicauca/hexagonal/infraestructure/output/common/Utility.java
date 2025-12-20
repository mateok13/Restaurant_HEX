package co.unicauca.hexagonal.infraestructure.output.common;

import com.google.gson.Gson;
import java.awt.Image;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.util.Base64;
import java.util.Properties;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import static java.awt.Image.SCALE_SMOOTH;

/**
 *
 * @author fallen
 */
public class Utility {
    
    /**
     * Cargar una propiedad de config.properties
     *
     * @param key llave de la propiedad
     * @return valor de la propiedad
     */
    public static String loadProperty(String key) {
        Properties property = new Properties();
        InputStream inputStream;

        try {
            inputStream = new FileInputStream("./config.properties");
            property.load(inputStream);
        } catch (IOException e) {
            System.out.println("Error al cargar el archivo");
        }

        return property.getProperty(key);
    }
    
    public static <T> String convertDtoToJson(T requestDto) {
        Gson gson = GsonConfig.getInstance();
        String requestJson = gson.toJson(requestDto);
        return requestJson;
    }
    
    public static <T> String convertDtoToJson(T requestDto, Type type) {
        Gson gson = GsonConfig.getInstance();
        String requestJson = gson.toJson(requestDto, type);
        return requestJson;
    }
    
    public static <T> T convertJsonToDTo(String responseJson, Type type) {
        Gson gson = GsonConfig.getInstance();
        return gson.fromJson(responseJson, type);
    }
    
    public static <T> T convertJsonToDTo(String responseJson, Class<T> type) {
        Gson gson = GsonConfig.getInstance();
        return gson.fromJson(responseJson, type);
    }
    
    /**
     * desencripta palabras encriptadas previamente
     * @param s
     * @return
     * @throws UnsupportedEncodingException 
     */
    public static String decrypt(String s) throws UnsupportedEncodingException {
        byte[] decode = Base64.getDecoder().decode(s.getBytes());
        return new String(decode, "utf-8");
    }
    
    /**
     * a partir de una ruta carga una imagen a un arrego de bytes
     * @param ruta hubicacion de la foto o imagen
     * @return arreglo de bytes que representan la foto
     */
    public static byte [] convertPhotoToByte(String pathPhoto) {
        byte[] icon;
        try {
            File pathFile = new File(pathPhoto);
            icon = new byte[(int)pathFile.length()];
            InputStream input = new FileInputStream(pathPhoto);
            input.read(icon);
        } catch (Exception ex) {
            return null;
        }
        return icon;
    }
    
    public static Icon createIcon(byte[] image, int width, int height) {
        Icon iconScalate;
        ImageIcon imageIcon = new ImageIcon(image);
        Image imageScalate = imageIcon.getImage().getScaledInstance(width, height, SCALE_SMOOTH);
        iconScalate = new ImageIcon(imageScalate);
        return iconScalate;
    }
}