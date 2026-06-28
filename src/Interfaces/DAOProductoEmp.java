package Interfaces;

import Modelos.Producto;
import java.util.List;

public interface DAOProductoEmp {
    public List<Producto> listar() throws Exception;
    public Producto getProductoId(int idProducto) throws Exception;
    public List<Producto> buscar(String nombre) throws Exception;
}