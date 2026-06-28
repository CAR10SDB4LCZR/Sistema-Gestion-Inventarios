package Interfaces;

import Modelos.Movimiento;
import java.util.Date;
import java.util.List;

public interface DAOMovimiento {
    public void registrar(Movimiento movimiento) throws Exception;
    public List<Movimiento> listaGeneral(Date fechaInicio, Date fechaFin) throws Exception;
    public List<Movimiento> listaIngresos(Date fechaInicio, Date fechaFin) throws Exception;
    public List<Movimiento> listaEgresos(Date fechaInicio, Date fechaFin) throws Exception;
    public float calcularTotalGeneral(Date fechaInicio, Date fechaFin) throws Exception;
    public float calcularTotalIngresos(Date fechaInicio, Date fechaFin) throws Exception;
    public float calcularTotalEgresos(Date fechaInicio, Date fechaFin) throws Exception;
}