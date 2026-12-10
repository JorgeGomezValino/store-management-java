/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.TiposDatos.TiposUsuarios.Usuario;
import aplicacion.TiposDatos.TiposUsuarios.Cliente;
import aplicacion.TiposDatos.TiposUsuarios.UsuarioAutenticado;
import aplicacion.TiposDatos.TiposUsuarios.UsuarioYaEstaAutenticadoException;
import aplicacion.TiposDatos.TiposUsuarios.Administrador;
import aplicacion.TiposDatos.Factura;
import aplicacion.TiposDatos.Pedido;
import aplicacion.TiposDatos.Incidencia;
import aplicacion.TiposDatos.Producto;
import aplicacion.TiposDatos.Resena;
import aplicacion.TiposDatos.Seccion;
import aplicacion.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;
import java.util.ArrayList;
import java.util.Map;

/**
 *
 * @author alumnogreibd
 */
public class FachadaBaseDatos {
    private FachadaAplicacion fa;
    private java.sql.Connection conexion;
    private DAOUsuarios DAOUsuarios;
    private DAOSecciones DAOSecciones;
    private DAOProductos DAOProductos;
    private DAOResenas DAOResenas;
    private DAOIncidencias DAOIncidencias;
    private DAOPedidos DAOPedidos;
    private DAOFacturas DAOFacturas;
    
    public FachadaBaseDatos (aplicacion.FachadaAplicacion fa) {
        
        Properties configuracion = new Properties();
        this.fa=fa;
        FileInputStream arqConfiguracion;

        try {
            arqConfiguracion = new FileInputStream("baseDatos.properties");
            configuracion.load(arqConfiguracion);
            arqConfiguracion.close();

            Properties usuario = new Properties();
     

            String gestor = configuracion.getProperty("gestor");

            usuario.setProperty("user", configuracion.getProperty("usuario"));
            usuario.setProperty("password", configuracion.getProperty("clave"));
            this.conexion=java.sql.DriverManager.getConnection("jdbc:"+gestor+"://"+
                    configuracion.getProperty("servidor")+":"+
                    configuracion.getProperty("puerto")+"/"+
                    configuracion.getProperty("baseDatos"),
                    usuario);

            DAOUsuarios = new DAOUsuarios(conexion, fa);
            DAOSecciones = new DAOSecciones(conexion, fa);
            DAOProductos = new DAOProductos(conexion, fa);
            DAOResenas = new DAOResenas(conexion, fa);
            DAOIncidencias = new DAOIncidencias(conexion, fa);
            DAOPedidos = new DAOPedidos(conexion, fa);
            DAOFacturas = new DAOFacturas(conexion, fa);

        } catch (FileNotFoundException f){
            System.out.println(f.getMessage());
            fa.mostrarExcepcion(f.getMessage());
        } catch (IOException i){
            System.out.println(i.getMessage());
            fa.mostrarExcepcion(i.getMessage());
        } 
        catch (java.sql.SQLException e){
            System.out.println(e.getMessage());
            fa.mostrarExcepcion(e.getMessage());
        }
    }
    
    /*** USUARIOS ***/
    public boolean existeUsuario(String idUsuario) {
        return DAOUsuarios.existeUsuario(idUsuario);
    }
    
    public boolean existeUsuarioAutenticado() {
        Usuario usuarioAutenticado = UsuarioAutenticado.getInstance();
        return (usuarioAutenticado != null);
    }
    
    public boolean comprobarAutenticacion(String idUsuario, String contrasena) {
        return DAOUsuarios.comprobarAutenticacion(idUsuario, contrasena);
    }
    
    public void insertarUsuario(Usuario usuario) {
        DAOUsuarios.insertarUsuario(usuario);
    }

    public void establecerUsuarioAutenticado(String idUsuario) {
        Usuario usuarioAutenticado = this.obtenerUsuario(idUsuario);
        
        try {
            UsuarioAutenticado.autenticar(usuarioAutenticado);
            this.fa.actualizarVPrincipal();
        } catch (UsuarioYaEstaAutenticadoException ex) {
            String msgEx = "FachadaBaseDatos.establecerUsuarioAutenticado(): " + ex.getMessage();
            System.out.println(msgEx);
            this.fa.mostrarExcepcion(msgEx);
        }
    }
    
    public Usuario obtenerUsuario(String idUsuario) {
        return DAOUsuarios.obtenerUsuario(idUsuario);
    }
    
    public Usuario obtenerUsuarioAutenticado() {
        return UsuarioAutenticado.getInstance();
    }
    
    public void cerrarSesionUsuarioAutenticado() {
        UsuarioAutenticado.cerrarSesion();
        this.fa.actualizarVPrincipal();
    }
    
    public void reestablecerUsuarioAutenticado(String idUsuario) {
        try {
            UsuarioAutenticado.cerrarSesion();
            UsuarioAutenticado.autenticar(DAOUsuarios.obtenerUsuario(idUsuario));
        } catch (UsuarioYaEstaAutenticadoException ex) {
            String msgEx = "FachadaBaseDatos.reestablecerUsuarioAutenticado(): " + ex.getMessage();
            System.out.println(msgEx);
            this.fa.mostrarExcepcion(msgEx);
        }
    }
    
    public void actualizarUsuario(Usuario usuario) {
        DAOUsuarios.actualizarUsuario(usuario);
        reestablecerUsuarioAutenticado(usuario.getIdUsuario());
    }
    
    public void actualizarAdministrador(Usuario usuario) {
        DAOUsuarios.actualizarUsuario(usuario);
    }
    
    public void actualizarCliente(Usuario usuario) {
        DAOUsuarios.actualizarUsuario(usuario);
    }
    
    public void actualizarUsuarioContrasena(Usuario usuario) {
        DAOUsuarios.actualizarUsuarioContrasena(usuario);
        reestablecerUsuarioAutenticado(usuario.getIdUsuario());
    }
    
    public void actualizarUsuarioNombreYDireccion(Usuario usuario) {
        DAOUsuarios.actualizarUsuarioNombreYDireccion(usuario);
        
        Usuario ua = UsuarioAutenticado.getInstance();
        ua.setNombreUsuario(usuario.getNombreUsuario());
        ua.setDireccion(usuario.getDireccion());
    }
    
    public int contarPedidosSinEntrega(String idUsuario) {
        return DAOUsuarios.contarPedidosSinEntrega(idUsuario);
    }
    
    public void eliminarUsuario(String id_usuario) {
        DAOUsuarios.eliminarUsuario(id_usuario);
    }
    
    public boolean esCliente(String idUsuario) {
        return DAOUsuarios.esCliente(idUsuario);
    }
    
    public boolean esAdministrador(String idUsuario) {
        return DAOUsuarios.esAdministrador(idUsuario);
    }
    
    public void insertarAdministrador(Administrador administrador) {
        DAOUsuarios.insertarAdministrador(administrador);
    }
    
    public void insertarUsuarioYAdministrador(Administrador administrador) {
        DAOUsuarios.insertarUsuarioYAdministrador(administrador);
    }
    
    public List<Administrador> consultarAdministradores(String idUsuario, String nombreUsuario) {
        return DAOUsuarios.consultarAdministradores(idUsuario, nombreUsuario);
    }
    
    public void insertarCliente(Cliente cliente) {
        DAOUsuarios.insertarCliente(cliente);
    }
    
    public void insertarUsuarioYCliente(Cliente cliente) {
        DAOUsuarios.insertarUsuarioYCliente(cliente);
    }
    
    public List<Cliente> consultarClientes(String idUsuario, String nombreUsuario) {
        return DAOUsuarios.consultarClientes(idUsuario, nombreUsuario);
    }
    
    /*** SECCIONES ***/
    public List<Seccion> obtenerSecciones() {
        return DAOSecciones.obtenerSecciones();
    }
    
    /*** PRODUCTOS ***/
    public List<Producto> obtenerProductosSeccion(String nombreSeccion) {
        return DAOProductos.obtenerProductosSeccion(nombreSeccion);
    }
    
    /*** RESENAS ***/
    public List<Resena> obtenerResenas(String idProducto){
        return DAOResenas.obtenerResenas(idProducto);
    }
    
    /*** INCIDENCIAS ***/
    public void insertarIncidencia(Incidencia i) {
        DAOIncidencias.insertarIncidencia(i);
    }
    
    /*** PEDIDOS ***/
    public List<Pedido> consultarPedidos(String idUsuario, String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        return DAOPedidos.consultarPedidos(idUsuario, idPedido, fechaEntrega, fechaPedido);
    }
    
    public List<Pedido> consultarPedidos(String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        return DAOPedidos.consultarPedidos(idPedido, fechaEntrega, fechaPedido);
    }
    
    public void cancelarPedido(String idPedido) {
        DAOPedidos.eliminarPedido(idPedido);
    }
    
    public void eliminarPedido(String idPedido) {
        DAOPedidos.eliminarPedido(idPedido);
    }
    
    public void insertarPedido(Map<Producto, Integer> carrito, String direccion, Usuario usuario) {
        DAOPedidos.insertarPedido(carrito, direccion, usuario);
    }
    
    public void actualizarPedido(String idPedido, Date sqlFechaEntrega) {
        DAOPedidos.actualizarPedido(idPedido, sqlFechaEntrega);
    }

    public List<Factura> obtenerFacturas() {
        return DAOFacturas.obtenerFacturas();
    }

    public List<Factura> consultarFacturas(String idFactura) {
        return DAOFacturas.consultarFacturas(idFactura);
    }
}
