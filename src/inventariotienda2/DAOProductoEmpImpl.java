package inventariotienda2;

import Interfaces.DAOProductoEmp;
import Modelos.Producto;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DAOProductoEmpImpl extends ConexionBD implements DAOProductoEmp{

    @Override
    public List<Producto> listar() throws Exception {
        List<Producto> lista = new ArrayList<>();
        try {
            this.conectarEmpleado();
            
            PreparedStatement st = this.conexion.prepareStatement(
                "SELECT p.*, pr.nombre AS nombre_proveedor " +
                "FROM Producto p " +
                "INNER JOIN Proveedor pr ON p.id_proveedor = pr.id_proveedor " +
                "ORDER BY p.id_producto"
            );
            ResultSet rs = st.executeQuery();
            
            while (rs.next()) {
                Producto producto = new Producto();
                producto.setId(rs.getInt("id_producto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setTipo(rs.getString("tipo"));
                producto.setUnidad_medida(rs.getString("unidad_medida"));
                producto.setPrecio_compra(rs.getFloat("precio_compra"));
                producto.setPrecio_venta(rs.getFloat("precio_venta"));
                producto.setStock(rs.getInt("stock"));
                producto.setNombre_proveedor(rs.getString("nombre_proveedor"));
                lista.add(producto);
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }
    
    @Override
    public Producto getProductoId(int idProducto) throws Exception {
        Producto producto = new Producto();
        try {
            this.conectarEmpleado();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Producto WHERE id_producto = ? LIMIT 1;");
            st.setInt(1, idProducto);
            
            ResultSet rs = st.executeQuery();
            
            if (rs.next()) {
                producto.setId(rs.getInt("id_producto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setTipo(rs.getString("tipo"));
                producto.setUnidad_medida(rs.getString("unidad_medida"));
                producto.setPrecio_compra(rs.getFloat("precio_compra"));
                producto.setPrecio_venta(rs.getFloat("precio_venta"));
                producto.setStock(rs.getInt("stock"));
                producto.setId_proveedor(rs.getInt("id_proveedor"));
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            throw e;
        }
        return producto;
    }

    @Override
    public List<Producto> buscar(String nombre) throws Exception {
        List<Producto> lista = new ArrayList<>();
        try{
            this.conectarEmpleado();
            
            PreparedStatement st = this.conexion.prepareStatement(
                "SELECT p.*, pr.nombre AS nombre_proveedor " +
                "FROM Producto p " +
                "INNER JOIN Proveedor pr ON p.id_proveedor = pr.id_proveedor " +
                "WHERE p.nombre LIKE ?"
            );
            st.setString(1, nombre + "%");
            
            ResultSet rs = st.executeQuery();
            
            while(rs.next()){
                Producto producto = new Producto();
                producto.setId(rs.getInt("id_producto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setTipo(rs.getString("tipo"));
                producto.setUnidad_medida(rs.getString("unidad_medida"));
                producto.setPrecio_compra(rs.getFloat("precio_compra"));
                producto.setPrecio_venta(rs.getFloat("precio_venta"));
                producto.setStock(rs.getInt("stock"));
                producto.setNombre_proveedor(rs.getString("nombre_proveedor"));
                lista.add(producto);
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