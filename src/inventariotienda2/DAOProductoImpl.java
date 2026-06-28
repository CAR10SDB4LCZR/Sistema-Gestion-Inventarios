package inventariotienda2;

import Interfaces.DAOProducto;
import Modelos.Producto;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DAOProductoImpl extends ConexionBD implements DAOProducto {
    
    @Override
    public void aniadir(Producto producto) throws Exception {
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("INSERT INTO Producto(nombre, descripcion, tipo, unidad_medida, precio_compra, precio_venta, stock, id_proveedor) VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
            st.setString(1, producto.getNombre());
            st.setString(2, producto.getDescripcion());
            st.setString(3, producto.getTipo());
            st.setString(4, producto.getUnidad_medida());
            st.setFloat(5, producto.getPrecio_compra());
            st.setFloat(6, producto.getPrecio_venta());
            st.setInt(7, producto.getStock());
            st.setInt(8, producto.getId_proveedor());

            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void editar(Producto producto) throws Exception {
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement(
                "UPDATE Producto SET nombre = ?, descripcion = ?, tipo = ?, unidad_medida = ?, precio_compra = ?, precio_venta = ?, stock = ?, id_proveedor = ? WHERE id_producto = ?"
            );
            st.setString(1, producto.getNombre());
            st.setString(2, producto.getDescripcion());
            st.setString(3, producto.getTipo());
            st.setString(4, producto.getUnidad_medida());
            st.setFloat(5, producto.getPrecio_compra());
            st.setFloat(6, producto.getPrecio_venta());
            st.setInt(7, producto.getStock());
            st.setInt(8, producto.getId_proveedor());
            st.setInt(9, producto.getId());
            
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void eliminar(int idProducto) throws Exception {
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM Producto WHERE id_producto = ?;");
            st.setInt(1, idProducto);
            
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public List<Producto> listar() throws Exception {
        List<Producto> lista = new ArrayList<>();
        try {
            this.conectar();
            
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
            this.conectar();
            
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
            this.conectar();
            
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