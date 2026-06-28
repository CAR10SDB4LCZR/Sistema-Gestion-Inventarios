package Interfaces;

import Modelos.Proveedor;
import java.util.List;

public interface DAOProveedor {
    public void aniadir(Proveedor proveedor) throws Exception;
    public void editar(Proveedor proveedor) throws Exception;
    public void eliminar(int idProveedor) throws Exception;
    public List<Proveedor> listar() throws Exception;
    public Proveedor getProveedorId(int idProveedor) throws Exception;
    public List<Proveedor> buscar(String nombre) throws Exception;
}