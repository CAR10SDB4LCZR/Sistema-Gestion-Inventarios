package inventariotienda2;

import Views.CrearAdmin;
import Views.InicioSesion;
import Interfaces.DAOUsuario;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        try{
            DAOUsuario dao = new DAOUsuarioImpl();
            
            int total = dao.contarAdmins();
            
            if(total == 0){
                new CrearAdmin().setVisible(true);
            } else {
                new InicioSesion().setVisible(true);
            }
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error al verificar administradores: " + e.getMessage());
        }
    }
}