package inventariotienda2;

import Interfaces.DAOProveedorEmp;
import Modelos.Proveedor;
import java.util.List;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

public class DAOProveedorEmpImpl extends ConexionBD implements DAOProveedorEmp{

    @Override
    public List<Proveedor> listar() throws Exception {
        List<Proveedor> lista = null;
        try{
            this.conectarEmpleado();
            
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
    public List<Proveedor> buscar(String nombre) throws Exception {
        List<Proveedor> lista = new ArrayList<>();
        try{
            this.conectarEmpleado();
            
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