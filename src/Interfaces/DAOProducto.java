package Interfaces;

import Modelos.Producto;
import java.util.List;

public interface DAOProducto {
    public void aniadir(Producto producto) throws Exception;
    public void editar(Producto producto) throws Exception;
    public void eliminar(int idProducto) throws Exception;
    public List<Producto> listar() throws Exception;
    public Producto getProductoId(int idProducto) throws Exception;
    public List<Producto> buscar(String nombre) throws Exception;
}