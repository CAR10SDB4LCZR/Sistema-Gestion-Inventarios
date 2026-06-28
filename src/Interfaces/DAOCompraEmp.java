package Interfaces;

import Modelos.Compra;
import java.util.List;

public interface DAOCompraEmp {
    public void agregar(Compra compra) throws Exception;
    public void quitar(int idCompra) throws Exception;
    public List<Compra> listar() throws Exception;
    public void incrementarStock() throws Exception;
    public void vaciarTabla() throws Exception;
}