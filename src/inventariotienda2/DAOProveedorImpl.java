package inventariotienda2;

import Interfaces.DAOProveedor;
import Modelos.Proveedor;
import java.util.List;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

public class DAOProveedorImpl extends ConexionBD implements DAOProveedor{

    @Override
    public void aniadir(Proveedor user) throws Exception {
        try{
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO Proveedor(nombre, correo, telefono, direccion) VALUES(?, ?, ?, ?)");
            st.setString(1, user.getNombre());
            st.setString(2, user.getCorreo());
            st.setString(3, user.getTelefono());
            st.setString(4, user.getDireccion());
            
            st.executeUpdate();
            st.close();
        }
        catch(Exception e){
            throw e;
        }
    }

    @Override
    public void editar(Modelos.Proveedor proveedor) throws Exception {
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("UPDATE Proveedor SET nombre = ?, correo = ?, telefono = ?, direccion = ? WHERE id_proveedor = ?");
            st.setString(1, proveedor.getNombre());
            st.setString(2, proveedor.getCorreo());
            st.setString(3, proveedor.getTelefono());
            st.setString(4, proveedor.getDireccion());
            st.setInt(5, proveedor.getId());
            
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }
    
    @Override
    public void eliminar(int idProveedor) throws Exception {
        try{
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM Proveedor WHERE id_proveedor = ?;");
            st.setInt(1, idProveedor);
            
            st.executeUpdate();
            st.close();
        }
        catch(Exception e){
            throw e;
        }
    }

    @Override
    public List<Proveedor> listar() throws Exception {
        List<Proveedor> lista = null;
        try{
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Proveedor;");
            lista = new ArrayList();
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                Proveedor proveedor = new Proveedor();
                proveedor.setId(rs.getInt("id_proveedor"));
                proveedor.setNombre(rs.getString("nombre"));
                proveedor.setCorreo(rs.getString("correo"));
                proveedor.setDireccion(rs.getString("direccion"));
                proveedor.setTelefono(rs.getString("telefono"));
                lista.add(proveedor);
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
    public Proveedor getProveedorId(int idProveedor) throws Exception {
        Proveedor proveedor = null;
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Proveedor WHERE id_proveedor = ? LIMIT 1;");
            st.setInt(1, idProveedor);
            
            ResultSet rs = st.executeQuery();

            if (rs.next()) {
                proveedor = new Proveedor();
                proveedor.setId(rs.getInt("id_proveedor"));
                proveedor.setNombre(rs.getString("nombre"));
                proveedor.setCorreo(rs.getString("correo"));
                proveedor.setTelefono(rs.getString("telefono"));
                proveedor.setDireccion(rs.getString("direccion"));
            }

            rs.close();
            st.close();
        }
        catch (Exception e) {
            throw e;
        }
        return proveedor;
    }

    @Override
    public List<Proveedor> buscar(String nombre) throws Exception {
        List<Proveedor> lista = new ArrayList<>();
        try{
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Proveedor WHERE nombre LIKE ?;");
            st.setString(1, nombre + "%");
            
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                Proveedor proveedor = new Proveedor();
                proveedor.setId(rs.getInt("id_proveedor"));
                proveedor.setNombre(rs.getString("nombre"));
                proveedor.setCorreo(rs.getString("correo"));
                proveedor.setDireccion(rs.getString("direccion"));
                proveedor.setTelefono(rs.getString("telefono"));
                lista.add(proveedor);
            }
            rs.close();
            st.close();
        }
        catch(Exception e){
            throw e;
        }
        return lista;
    }
}