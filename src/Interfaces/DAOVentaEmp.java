package Interfaces;

import Modelos.Venta;
import java.util.List;

public interface DAOVentaEmp {
    public void agregar(Venta venta) throws Exception;
    public void quitar(int idVenta) throws Exception;
    public List<Venta> listar() throws Exception;
    public void restarStock() throws Exception;
    public void vaciarTabla() throws Exception;
}