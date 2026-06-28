package inventariotienda2;

import Interfaces.DAOCompraEmp;
import Modelos.Compra;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.util.List;

public class DAOCompraEmpImpl extends ConexionBD implements DAOCompraEmp{
    @Override
    public void agregar(Compra compra) throws Exception {
        try {
            this.conectarEmpleado();
            
            PreparedStatement st = this.conexion.prepareStatement(
                "INSERT INTO Compra(id_producto, id_proveedor, cantidad, precio_unitario, precio_total) VALUES(?, ?, ?, ?, ?)"
            );
            st.setInt(1, compra.getId_producto());
            st.setInt(2, compra.getId_proveedor());
            st.setInt(3, compra.getCantidad());
            st.setFloat(4, compra.getPrecio_unitario());
            st.setFloat(5, compra.getPrecio_total());

            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void quitar(int idCompra) throws Exception {
        try {
            this.conectarEmpleado();
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM Compra WHERE id_compra = ?;");
            st.setInt(1, idCompra);
            
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public List<Compra> listar() throws Exception {
        List<Compra> lista = new ArrayList<>();
        try {
            this.conectarEmpleado();
            
            String sql = """
                SELECT 
                    c.id_compra,
                    p.nombre AS nombre_producto,
                    c.cantidad,
                    c.precio_unitario,
                    c.precio_total,
                    pr.nombre AS nombre_proveedor
                FROM Compra c
                JOIN Producto p ON c.id_producto = p.id_producto
                JOIN Proveedor pr ON c.id_proveedor = pr.id_proveedor
                ORDER BY id_compra;
            """;

            PreparedStatement st = this.conexion.prepareStatement(sql);
            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                Compra compra = new Compra();
                compra.setId(rs.getInt("id_compra"));
                compra.setNombre_producto(rs.getString("nombre_producto"));
                compra.setCantidad(rs.getInt("cantidad"));
                compra.setPrecio_unitario(rs.getFloat("precio_unitario"));
                compra.setPrecio_total(rs.getFloat("precio_total"));
                compra.setNombre_proveedor(rs.getString("nombre_proveedor"));
                lista.add(compra);
            }

            rs.close();
            st.close();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public void incrementarStock() throws Exception {
        try {
            this.conectarEmpleado();
            
            String sql = """
                UPDATE Producto p
                JOIN (
                    SELECT id_producto, SUM(cantidad) AS total_cantidad
                    FROM Compra
                    GROUP BY id_producto
                ) AS sub ON p.id_producto = sub.id_producto
                SET p.stock = p.stock + sub.total_cantidad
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
            
            PreparedStatement st = this.conexion.prepareStatement("DELETE FROM Compra");
            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }
}