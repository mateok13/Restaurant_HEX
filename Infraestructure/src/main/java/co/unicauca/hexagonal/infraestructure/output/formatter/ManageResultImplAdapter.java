package co.unicauca.hexagonal.infraestructure.output.formatter;

import co.unicauca.hexagonal.application.output.ManageResultIntPort;
import java.awt.Component;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author fallen
 */
public class ManageResultImplAdapter implements ManageResultIntPort {
    
    private Component parentComponent;
    
    public ManageResultImplAdapter(Component parentComponent) {
        this.parentComponent = parentComponent;
    }

    @Override
    public void returnResultErrorDuplicate(String message) {
        JOptionPane.showConfirmDialog(this.parentComponent, message, "ERROR Duplicate entity", JOptionPane.CLOSED_OPTION);
    }

    @Override
    public void returnResultErrorNotFound(String message) {
        JOptionPane.showConfirmDialog(this.parentComponent, message, "ERROR not found", JOptionPane.CLOSED_OPTION);
    }

    @Override
    public void returnResultExceptionsSystem(String message) {
        JOptionPane.showConfirmDialog(this.parentComponent, message, "ERROR System", JOptionPane.CLOSED_OPTION);
    }

    @Override
    public void mapperResultExceptionInLogger(String originClassname, Exception ex) {
        Logger.getLogger(originClassname).log(Level.SEVERE, ex.getMessage(), ex);
    }   

    @Override
    public void showMessageSuccesAction(String message) {
        JOptionPane.showMessageDialog(this.parentComponent, message);
    }
    
    @Override
    public int showMessageSuccesWithResponseAction(String title, String message) {
        return JOptionPane.showConfirmDialog(this.parentComponent, message, title, JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
    }

    @Override
    public void returnResultErrorGeneric(String title, String message) {
        JOptionPane.showConfirmDialog(this.parentComponent, message, title, JOptionPane.CLOSED_OPTION);
    }
}