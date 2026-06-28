package inventariotienda2;

import Interfaces.DAOVentaEmp;
import Modelos.Venta;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.util.List;

public class DAOVentaEmpImpl extends ConexionBD implements DAOVentaEmp{
    @Override
    public void agregar(Venta venta) throws Exception {
        try {
            this.conectarEmpleado();
            
            PreparedStatement st = this.conexion.prepareStatement(
                "INSERT INTO Venta(id_producto, id_usuario, cantidad, precio_unitario, precio_total) VALUES(?, ?, ?, ?, ?)"
            );
            st.setInt(1, venta.getId_producto());
            st.setInt(2, venta.getId_usuario());
            st.setInt(3, venta.getCantidad());
            st.setFloat(4, venta.getPrecio_unitario());
            st.setFloat(5, venta.getPrecio_total());
            
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void quitar(int idVenta) throws Exception {
        try {
            this.conectarEmpleado();
            
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM Venta WHERE id_venta = ?;");
            st.setInt(1, idVenta);
            
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public List<Venta> listar() throws Exception {
        List<Venta> lista = new ArrayList<>();
        try {
            this.conectarEmpleado();
            
            String sql = """
                SELECT 
                    v.id_venta,
                    p.nombre AS nombre_producto,
                    v.cantidad,
                    v.precio_unitario,
                    v.precio_total
                FROM Venta v
                JOIN Producto p ON v.id_producto = p.id_producto
                ORDER BY id_venta;
            """;
            
            PreparedStatement st = this.conexion.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                Venta venta = new Venta();
                venta.setId(rs.getInt("id_venta"));
                venta.setNombre_producto(rs.getString("nombre_producto"));
                venta.setCantidad(rs.getInt("cantidad"));
                venta.setPrecio_unitario(rs.getFloat("precio_unitario"));
                venta.setPrecio_total(rs.getFloat("precio_total"));
                lista.add(venta);
            }

            rs.close();
            st.close();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public void restarStock() throws Exception {
        try {
            this.conectarEmpleado();
            
            String sql = """
                UPDATE Producto p
                JOIN (
                    SELECT id_producto, SUM(cantidad) AS total_cantidad
                    FROM Venta
                    GROUP BY id_producto
                ) AS sub ON p.id_producto = sub.id_producto
                SET p.stock = p.stock - sub.total_cantidad
            """;
            PreparedStatement st = this.conexion.prepareStatement(sql);
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void vaciarTabla() throws Exception {
        try {
            this.conectarEmpleado();
            
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM Venta");
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }
}