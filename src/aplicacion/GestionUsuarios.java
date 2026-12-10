/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;
import aplicacion.TiposDatos.TiposUsuarios.Usuario;
import aplicacion.TiposDatos.TiposUsuarios.Cliente;
import aplicacion.TiposDatos.TiposUsuarios.Administrador;
import gui.FachadaGui;
import baseDatos.FachadaBaseDatos;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class GestionUsuarios {
    
    private FachadaGui fgui;
    private FachadaBaseDatos fbd;
    
    public GestionUsuarios(FachadaGui fgui, FachadaBaseDatos fbd) {
        this.fgui = fgui;
        this.fbd = fbd;
    }
    
    public boolean existeUsuario(String idUsuario) {
        return fbd.existeUsuario(idUsuario);
    }
    
    public boolean existeUsuarioAutenticado() {
        return fbd.existeUsuarioAutenticado();
    }
    
    public boolean comprobarAutenticacion(String idUsuario, String contrasena) {
        return fbd.comprobarAutenticacion(idUsuario, contrasena);
    }
    
    public void insertarUsuario(Usuario usuario) {
        fbd.insertarUsuario(usuario);
    }

    public void establecerUsuarioAutenticado(String idUsuario) {
        fbd.establecerUsuarioAutenticado(idUsuario);
    }
    
    public void reestablecerUsuarioAutenticado(String idUsuario) {
        fbd.reestablecerUsuarioAutenticado(idUsuario);
    }
    
    public Usuario obtenerUsuario(String idUsuario) {
        return fbd.obtenerUsuario(idUsuario);
    }
    
    public Usuario obtenerUsuarioAutenticado() {
        return fbd.obtenerUsuarioAutenticado();
    }
    
    public void cerrarSesionUsuarioAutenticado() {
        fbd.cerrarSesionUsuarioAutenticado();
    }
    
    public void actualizarUsuario(Usuario usuario) {
        fbd.actualizarUsuario(usuario);
    }
    
    public void actualizarAdministrador(Usuario usuario) {
        fbd.actualizarAdministrador(usuario);
    }
    
    public void actualizarCliente(Usuario usuario) {
        fbd.actualizarCliente(usuario);
    }
    
    public void actualizarUsuarioContrasena(Usuario usuario) {
        fbd.actualizarUsuarioContrasena(usuario);
    }
    
    public void actualizarUsuarioNombreYDireccion(Usuario usuario) {
        fbd.actualizarUsuarioNombreYDireccion(usuario);
    }
    
    public int contarPedidosSinEntrega(String idUsuario) {
        return fbd.contarPedidosSinEntrega(idUsuario);
    }
    
    public void eliminarUsuario(String idUsuario) {
        fbd.eliminarUsuario(idUsuario);
    }
    
    public boolean esCliente(String idUsuario) {
        return fbd.esCliente(idUsuario);
    }
    
    public boolean esAdministrador(String idUsuario) {
        return fbd.esAdministrador(idUsuario);
    }
    
    public void insertarAdministrador(Administrador administrador) {
        fbd.insertarAdministrador(administrador);
    }
    
    public void insertarUsuarioYAdministrador(Administrador administrador) {
        fbd.insertarUsuarioYAdministrador(administrador);
    }
    
    public List<Administrador> consultarAdministradores(String idUsuario, String nombreUsuario) {
        return fbd.consultarAdministradores(idUsuario, nombreUsuario);
    }
    
    public void insertarCliente(Cliente cliente) {
        fbd.insertarCliente(cliente);
    }
    
    public void insertarUsuarioYCliente(Cliente cliente) {
        fbd.insertarUsuarioYCliente(cliente);
    }
    
    public List<Cliente> consultarClientes(String idUsuario, String nombreUsuario) {
        return fbd.consultarClientes(idUsuario, nombreUsuario);
    }
}
