package Interfaces;

import Modelos.Proveedor;
import java.util.List;

public interface DAOProveedorEmp {
    public List<Proveedor> listar() throws Exception;
    public List<Proveedor> buscar(String nombre) throws Exception;
}