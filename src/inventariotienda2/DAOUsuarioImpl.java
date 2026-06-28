package inventariotienda2;

import Interfaces.DAOUsuario;
import Modelos.Usuario;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

public class DAOUsuarioImpl extends ConexionBD implements DAOUsuario{
    @Override
    public void aniadir(Usuario user) throws Exception {
        try{
            this.conectar();
            
            CallableStatement cs = this.conexion.prepareCall("{ call RegistrarUsuario(?, ?, ?, ?, ?) }");
            cs.setString(1, user.getNombre());
            cs.setString(2, user.getCargo());
            cs.setString(3, user.getTelefono());
            cs.setString(4, user.getCorreo());
            cs.setString(5, user.getContrasenia());
            
            cs.executeUpdate();
            cs.close();
        }
        catch(Exception e){
            throw e;
        }
    }

    @Override
    public void editar(Usuario user) throws Exception {
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement(
                "UPDATE Usuario SET nombre = ?, cargo = ?, telefono = ?, correo = ?, contrasena = ? WHERE id_usuario = ?"
            );
            st.setString(1, user.getNombre());
            st.setString(2, user.getCargo());
            st.setString(3, user.getTelefono());
            st.setString(4, user.getCorreo());
            st.setString(5, user.getContrasenia());
            st.setInt(6, user.getId());
            
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void eliminar(int idUsuario) throws Exception {
        try{
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM Usuario WHERE id_usuario = ?;");
            st.setInt(1, idUsuario);

            st.executeUpdate();
            st.close();
        }
        catch(Exception e){
            throw e;
        }
    }

    @Override
    public List<Usuario> listar() throws Exception {
        List<Usuario> lista = null;
        try{
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Usuario;");
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                Usuario user = new Usuario();
                user.setId(rs.getInt("id_usuario"));
                user.setNombre(rs.getString("nombre"));
                user.setCargo(rs.getString("cargo"));
                user.setTelefono(rs.getString("telefono"));
                user.setCorreo(rs.getString("correo"));
                user.setContrasenia(rs.getString("contrasena"));
                lista.add(user);
            }
            rs.close();
            st.close();
        }
        catch(Exception e){
            throw e;
        }
        return lista;
    }

    @Override
    public Usuario getUsuarioId(int idUsuario) throws Exception {
        Usuario user = new Usuario();
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Usuario WHERE id_usuario = ? LIMIT 1;");
            st.setInt(1, idUsuario);
            
            ResultSet rs = st.executeQuery();
            
            if (rs.next()) {
                user.setId(rs.getInt("id_usuario"));
                user.setNombre(rs.getString("nombre"));
                user.setCargo(rs.getString("cargo"));
                user.setTelefono(rs.getString("telefono"));
                user.setCorreo(rs.getString("correo"));
                user.setContrasenia(rs.getString("contrasena"));
            }
            
            rs.close();
            st.close();
        }
        catch (Exception e) {
            throw e;
        }
        return user;
    }

    @Override
    public Usuario validarUsuario(String nombre, String contrasenia) throws Exception {
        Usuario usuario = null;

        try {
            this.conectar();

            CallableStatement cs = this.conexion.prepareCall("{ call ValidarUsuario(?, ?) }");
            cs.setString(1, nombre);
            cs.setString(2, contrasenia);

            ResultSet rs = cs.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setId(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCargo(rs.getString("cargo"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setContrasenia(rs.getString("contrasena"));
                usuario.setEstadoCuenta(rs.getString("estado_cuenta"));
            }

            rs.close();
            cs.close();
        } catch (Exception e) {
            throw e;
        }

        return usuario;
    }

    @Override
    public List<Usuario> buscar(String nombre) throws Exception {
        List<Usuario> lista = new ArrayList<>();
        try{
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Usuario WHERE nombre LIKE ?;");
            st.setString(1, nombre + "%");
            
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                Usuario user = new Usuario();
                user.setId(rs.getInt("id_usuario"));
                user.setNombre(rs.getString("nombre"));
                user.setCargo(rs.getString("cargo"));
                user.setTelefono(rs.getString("telefono"));
                user.setCorreo(rs.getString("correo"));
                user.setContrasenia(rs.getString("contrasena"));
                lista.add(user);
            }
            rs.close();
            st.close();
        }
        catch(Exception e){
            throw e;
        }
        return lista;
    }

    @Override
    public int contarAdmins() throws Exception {
        int total = 0;
        try{
            this.conectar();
            
            CallableStatement cs = this.conexion.prepareCall("{ call ContarAdministradores(?) }");
            cs.registerOutParameter(1, java.sql.Types.INTEGER);
            
            cs.execute();
            total = cs.getInt(1);
            cs.close();
        } catch(Exception e) {
            throw e;
        }
        return total;
    }
}