package Interfaces;

import Modelos.Usuario;
import java.util.List;

public interface DAOUsuario {
    public void aniadir(Usuario user) throws Exception;
    public void editar(Usuario user) throws Exception;
    public void eliminar(int idUsuario) throws Exception;
    public List<Usuario> listar() throws Exception;
    public Usuario getUsuarioId(int idUsuario) throws Exception;
    public Usuario validarUsuario(String nombre, String contrasenia) throws Exception;
    public List<Usuario> buscar(String nombre) throws Exception;
    public int contarAdmins() throws Exception;
}