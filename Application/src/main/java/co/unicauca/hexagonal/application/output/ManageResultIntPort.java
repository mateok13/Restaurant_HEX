package co.unicauca.hexagonal.application.output;

/**
 *
 * @author fallen
 */
public interface ManageResultIntPort {
    
    public void returnResultErrorDuplicate(String message);
    
    public void returnResultErrorNotFound(String message);
    
    public void returnResultExceptionsSystem(String message);
    
    public void mapperResultExceptionInLogger(String originClassname, Exception ex);
    
    public void showMessageSuccesAction(String message);
    
    public int showMessageSuccesWithResponseAction(String title, String message);
    
    public void returnResultErrorGeneric(String title, String message);
}
