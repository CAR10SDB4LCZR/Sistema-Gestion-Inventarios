package inventariotienda2;

import Interfaces.DAOMovimiento;
import Modelos.Movimiento;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class DAOMovimientoImpl extends ConexionBD implements DAOMovimiento{

    @Override
    public void registrar(Movimiento movimiento) throws Exception {
        try {
            this.conectar();
            
            PreparedStatement st = this.conexion.prepareStatement(
                "INSERT INTO Movimiento(tipo, descripcion, monto) VALUES(?, ?, ?)"
            );
            st.setString(1, movimiento.getTipo());
            st.setString(2, movimiento.getDescripcion());
            st.setFloat(3, movimiento.getMonto());

            st.executeUpdate();
            st.close();
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public List<Movimiento> listaGeneral(Date fechaInicio, Date fechaFin) throws Exception {
        List<Movimiento> lista = new ArrayList<>();
        try{
            this.conectar();
            
            Calendar calI = Calendar.getInstance();
            calI.setTime(fechaInicio);
            calI.set(Calendar.HOUR_OF_DAY, 0);
            calI.set(Calendar.MINUTE, 0);
            calI.set(Calendar.SECOND, 0);
            calI.set(Calendar.MILLISECOND, 0);
            Date fechaInicioAjustada = calI.getTime();
            
            Calendar calF = Calendar.getInstance();
            calF.setTime(fechaFin);
            calF.set(Calendar.HOUR_OF_DAY, 23);
            calF.set(Calendar.MINUTE, 59);
            calF.set(Calendar.SECOND, 59);
            calF.set(Calendar.MILLISECOND, 999);
            Date fechaFinAjustada = calF.getTime();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Movimiento WHERE fecha BETWEEN ? AND ?;");
            st.setTimestamp(1, new java.sql.Timestamp(fechaInicioAjustada.getTime()));
            st.setTimestamp(2, new java.sql.Timestamp(fechaFinAjustada.getTime()));
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Movimiento movimiento = new Movimiento();
                movimiento.setId(rs.getInt("id_movimiento"));
                movimiento.setTipo(rs.getString("tipo"));
                movimiento.setDescripcion(rs.getString("descripcion"));
                movimiento.setMonto(rs.getFloat("monto"));
                movimiento.setFecha(rs.getDate("fecha"));
                lista.add(movimiento);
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
    public List<Movimiento> listaIngresos(Date fechaInicio, Date fechaFin) throws Exception {
        List<Movimiento> lista = new ArrayList<>();
        try{
            this.conectar();
            
            Calendar calI = Calendar.getInstance();
            calI.setTime(fechaInicio);
            calI.set(Calendar.HOUR_OF_DAY, 0);
            calI.set(Calendar.MINUTE, 0);
            calI.set(Calendar.SECOND, 0);
            calI.set(Calendar.MILLISECOND, 0);
            Date fechaInicioAjustada = calI.getTime();
            
            Calendar calF = Calendar.getInstance();
            calF.setTime(fechaFin);
            calF.set(Calendar.HOUR_OF_DAY, 23);
            calF.set(Calendar.MINUTE, 59);
            calF.set(Calendar.SECOND, 59);
            calF.set(Calendar.MILLISECOND, 999);
            Date fechaFinAjustada = calF.getTime();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Movimiento WHERE tipo = 'Ingreso' AND fecha BETWEEN ? AND ?;");
            st.setTimestamp(1, new java.sql.Timestamp(fechaInicioAjustada.getTime()));
            st.setTimestamp(2, new java.sql.Timestamp(fechaFinAjustada.getTime()));
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Movimiento movimiento = new Movimiento();
                movimiento.setId(rs.getInt("id_movimiento"));
                movimiento.setTipo(rs.getString("tipo"));
                movimiento.setDescripcion(rs.getString("descripcion"));
                movimiento.setMonto(rs.getFloat("monto"));
                movimiento.setFecha(rs.getDate("fecha"));
                lista.add(movimiento);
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
    public List<Movimiento> listaEgresos(Date fechaInicio, Date fechaFin) throws Exception {
        List<Movimiento> lista = new ArrayList<>();
        try{
            this.conectar();
            
            Calendar calI = Calendar.getInstance();
            calI.setTime(fechaInicio);
            calI.set(Calendar.HOUR_OF_DAY, 0);
            calI.set(Calendar.MINUTE, 0);
            calI.set(Calendar.SECOND, 0);
            calI.set(Calendar.MILLISECOND, 0);
            Date fechaInicioAjustada = calI.getTime();
            
            Calendar calF = Calendar.getInstance();
            calF.setTime(fechaFin);
            calF.set(Calendar.HOUR_OF_DAY, 23);
            calF.set(Calendar.MINUTE, 59);
            calF.set(Calendar.SECOND, 59);
            calF.set(Calendar.MILLISECOND, 999);
            Date fechaFinAjustada = calF.getTime();
            
            PreparedStatement st = this.conexion.prepareStatement("SELECT * FROM Movimiento WHERE tipo = 'Egreso' AND fecha BETWEEN ? AND ?;");
            st.setTimestamp(1, new java.sql.Timestamp(fechaInicioAjustada.getTime()));
            st.setTimestamp(2, new java.sql.Timestamp(fechaFinAjustada.getTime()));
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Movimiento movimiento = new Movimiento();
                movimiento.setId(rs.getInt("id_movimiento"));
                movimiento.setTipo(rs.getString("tipo"));
                movimiento.setDescripcion(rs.getString("descripcion"));
                movimiento.setMonto(rs.getFloat("monto"));
                movimiento.setFecha(rs.getDate("fecha"));
                lista.add(movimiento);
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
    public float calcularTotalGeneral(Date fechaInicio, Date fechaFin) {
        float total = 0;
        try {
            this.conectar();
            
            Calendar calI = Calendar.getInstance();
            calI.setTime(fechaInicio);
            calI.set(Calendar.HOUR_OF_DAY, 0);
            calI.set(Calendar.MINUTE, 0);
            calI.set(Calendar.SECOND, 0);
            calI.set(Calendar.MILLISECOND, 0);
            Date fechaInicioAjustada = calI.getTime();
            
            Calendar calF = Calendar.getInstance();
            calF.setTime(fechaFin);
            calF.set(Calendar.HOUR_OF_DAY, 23);
            calF.set(Calendar.MINUTE, 59);
            calF.set(Calendar.SECOND, 59);
            calF.set(Calendar.MILLISECOND, 999);
            Date fechaFinAjustada = calF.getTime();

            PreparedStatement ps = this.conexion.prepareStatement("SELECT CalcularBalanceGenaral(?, ?)");
            ps.setTimestamp(1, new java.sql.Timestamp(fechaInicioAjustada.getTime()));
            ps.setTimestamp(2, new java.sql.Timestamp(fechaFinAjustada.getTime()));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getFloat(1);
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new RuntimeException("Error al calcular el balance: " + e.getMessage(), e);
        }
        return total; 
    }

    @Override
    public float calcularTotalIngresos(Date fechaInicio, Date fechaFin) throws Exception {
        float total = 0;
        try {
            this.conectar();

            Calendar calI = Calendar.getInstance();
            calI.setTime(fechaInicio);
            calI.set(Calendar.HOUR_OF_DAY, 0);
            calI.set(Calendar.MINUTE, 0);
            calI.set(Calendar.SECOND, 0);
            calI.set(Calendar.MILLISECOND, 0);
            Date fechaInicioAjustada = calI.getTime();
            
            Calendar calF = Calendar.getInstance();
            calF.setTime(fechaFin);
            calF.set(Calendar.HOUR_OF_DAY, 23);
            calF.set(Calendar.MINUTE, 59);
            calF.set(Calendar.SECOND, 59);
            calF.set(Calendar.MILLISECOND, 999);
            Date fechaFinAjustada = calF.getTime();
            
            PreparedStatement ps = this.conexion.prepareStatement("SELECT CalcularIngresos(?, ?)");
            ps.setTimestamp(1, new java.sql.Timestamp(fechaInicioAjustada.getTime()));
            ps.setTimestamp(2, new java.sql.Timestamp(fechaFinAjustada.getTime()));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getFloat(1);
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new RuntimeException("Error al calcular el balance: " + e.getMessage(), e);
        }
        return total;
    }

    @Override
    public float calcularTotalEgresos(Date fechaInicio, Date fechaFin) throws Exception {
        float total = 0;
        try {
            this.conectar();

            Calendar calI = Calendar.getInstance();
            calI.setTime(fechaInicio);
            calI.set(Calendar.HOUR_OF_DAY, 0);
            calI.set(Calendar.MINUTE, 0);
            calI.set(Calendar.SECOND, 0);
            calI.set(Calendar.MILLISECOND, 0);
            Date fechaInicioAjustada = calI.getTime();
            
            Calendar calF = Calendar.getInstance();
            calF.setTime(fechaFin);
            calF.set(Calendar.HOUR_OF_DAY, 23);
            calF.set(Calendar.MINUTE, 59);
            calF.set(Calendar.SECOND, 59);
            calF.set(Calendar.MILLISECOND, 999);
            Date fechaFinAjustada = calF.getTime();
            
            PreparedStatement ps = this.conexion.prepareStatement("SELECT CalcularEgresos(?, ?)");
            ps.setTimestamp(1, new java.sql.Timestamp(fechaInicioAjustada.getTime()));
            ps.setTimestamp(2, new java.sql.Timestamp(fechaFinAjustada.getTime()));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getFloat(1);
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new RuntimeException("Error al calcular el balance: " + e.getMessage(), e);
        }
        return total;
    }
}