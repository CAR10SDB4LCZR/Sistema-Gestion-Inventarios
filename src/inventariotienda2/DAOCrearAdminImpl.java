package inventariotienda2;

import Interfaces.DAOCrearAdmin;
import java.sql.PreparedStatement;
import Modelos.Usuario;

public class DAOCrearAdminImpl extends ConexionBD implements DAOCrearAdmin{

    @Override
    public void crear(Usuario user) throws Exception {
        try{
            this.conectar();
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO Usuario(nombre, cargo, telefono, correo, contrasena) VALUES(?, ?, ?, ?, ?)");
            st.setString(1, user.getNombre());
            st.setString(2, user.getCargo());
            st.setString(3, user.getTelefono());
            st.setString(4, user.getCorreo());
            st.setString(5, user.getContrasenia());
            
            st.executeUpdate();
            st.close();
        }
        catch(Exception e){
            throw e;
        }
    }
}