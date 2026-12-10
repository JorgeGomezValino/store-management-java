/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import aplicacion.TiposDatos.*;
import aplicacion.TiposDatos.TiposUsuarios.*;
import java.sql.Date;
import java.util.List;
import java.util.Map;

/**
 *
 * @author alumnogreibd
 */
public class FachadaAplicacion {
    
    gui.FachadaGui fgui;
    baseDatos.FachadaBaseDatos fbd;
    GestionUsuarios gu;
    GestionSecciones gs;
    GestionProductos gp;
    GestionResenas gr;
    GestionIncidencias gi;
    GestionPedidos gpe;
    GestionFacturas gf;
    
    private Carrito carrito;
    
    public FachadaAplicacion() {
        fgui = new gui.FachadaGui(this);
        fbd= new baseDatos.FachadaBaseDatos(this);
        gu = new GestionUsuarios(fgui, fbd);
        gs = new GestionSecciones(fgui, fbd);
        gp = new GestionProductos(fgui, fbd);
        gr = new GestionResenas(fgui, fbd);
        gi = new GestionIncidencias(fgui, fbd);
        gpe = new GestionPedidos(fgui, fbd);
        gf = new GestionFacturas(fgui, fbd);
        
        this.carrito = new Carrito();
        
        fgui.actualizarVPrincipal();
    }

    public static void main(String args[]) {
        FachadaAplicacion fa;

        fa = new FachadaAplicacion();
        fa.iniciarVPrincipal();
    }
    
    /*** VENTANAS ***/
    public void iniciarVPrincipal() {
        fgui.iniciarVPrincipal();
    }
    
    public void actualizarVPrincipal() {
        fgui.actualizarVPrincipal();
    }
    
    public void iniciarVInicioSesion() {
        fgui.iniciarVInicioSesion();
    }
    
    public void iniciarVPerfil() {
        fgui.iniciarVPerfil();
    }
    
    public void actualizarVPerfil() {
        fgui.actualizarVPerfil();
    }
    
    public void iniciarVCambioContrasena() {
        fgui.iniciarVCambioContrasena();
    }
    
    public void iniciarVRegistroUsuario() {
        fgui.iniciarVRegistroUsuario();
    }
    
    public void iniciarVSecciones() {
        fgui.iniciarVSecciones();
    }
    
    public void iniciarVProductosSeccion(Seccion seccionSeleccionada) {
        fgui.iniciarVProductosSeccion(seccionSeleccionada);
    }
    
    public void iniciarVProducto(Producto productoSeleccionado) {
        fgui.iniciarVProducto(productoSeleccionado);
    }
    
    public void iniciarVIncidencias() {
        fgui.iniciarVIncidencias();
    }
    
    public void iniciarVPedidos() {
        fgui.iniciarVPedidos();
    }
    
    public void iniciarVAdministracion() {
        fgui.iniciarVAdministracion();
    }
    
    public void iniciarVAdministradores() {
        fgui.iniciarVAdministradores();
    }
    
    public void iniciarVClientes() {
        fgui.iniciarVClientes();
    }
    
    public void iniciarVFacturas() {
        fgui.iniciarVFacturas();
    }
    
    public void mostrarExcepcion(String e) {
        fgui.mostrarExcepcion(e);
    }
    
    public void mostrarError(Exception e) {
        fgui.mostrarExcepcion(e.getMessage());
    }
    
    public void mostrarMensaje(String texto, String titulo, boolean error) {
        fgui.mostrarMensaje(texto, titulo, error);
    }
    
    /*** USUARIOS ***/
    public boolean existeUsuario(String idUsuario) {
        return gu.existeUsuario(idUsuario);
    }
    
    public boolean existeUsuarioAutenticado() {
        return gu.existeUsuarioAutenticado();
    }
    
    public boolean comprobarAutenticacion(String idUsuario, String contrasena) {
        return gu.comprobarAutenticacion(idUsuario, contrasena);
    }
    
    public void establecerUsuarioAutenticado(String idUsuario) {
        gu.establecerUsuarioAutenticado(idUsuario);
    }
    
    public void reestablecerUsuarioAutenticado(String idUsuario) {
        gu.reestablecerUsuarioAutenticado(idUsuario);
    }
    
    public void insertarUsuario(Usuario usuario) {
        gu.insertarUsuario(usuario);
    }
    
    public Usuario obtenerUsuario(String idUsuario) {
        return gu.obtenerUsuario(idUsuario);
    }
    
    public Usuario obtenerUsuarioAutenticado() {
        return gu.obtenerUsuarioAutenticado();
    }
    
    public void cerrarSesionUsuarioAutenticado() {
        gu.cerrarSesionUsuarioAutenticado();
    }
    
    public void actualizarUsuario(Usuario usuario) {
        gu.actualizarUsuario(usuario);
    }
    
    public void actualizarAdministrador(Usuario usuario) {
        gu.actualizarAdministrador(usuario);
    }
    
    public void actualizarCliente(Usuario usuario) {
        gu.actualizarCliente(usuario);
    }
    
    public void actualizarUsuarioContrasena(Usuario usuario) {
        gu.actualizarUsuarioContrasena(usuario);
    }
    
    public void actualizarUsuarioNombreYDireccion(Usuario usuario) {
        gu.actualizarUsuarioNombreYDireccion(usuario);
    }
    
    public int contarPedidosSinEntrega(String idUsuario) {
        return gu.contarPedidosSinEntrega(idUsuario);
    }
    
    public void eliminarUsuario(String idUsuario) {
        gu.eliminarUsuario(idUsuario);
    }
    
    public boolean esCliente(String idUsuario) {
        return gu.esCliente(idUsuario);
    }
    
    public boolean esAdministrador(String idUsuario) {
        return gu.esAdministrador(idUsuario);
    }
    
    public void insertarAdministrador(Administrador administrador) {
        gu.insertarAdministrador(administrador);
    }
    
    public void insertarUsuarioYAdministrador(Administrador administrador) {
        gu.insertarUsuarioYAdministrador(administrador);
    }
    
    public List<Administrador> consultarAdministradores(String idUsuario, String nombreUsuario) {
        return gu.consultarAdministradores(idUsuario, nombreUsuario);
    }
    
    public void insertarCliente(Cliente cliente) {
        gu.insertarCliente(cliente);
    }
    
    public void insertarUsuarioYCliente(Cliente cliente) {
        gu.insertarUsuarioYCliente(cliente);
    }
    
    public List<Cliente> consultarClientes(String idUsuario, String nombreUsuario) {
        return gu.consultarClientes(idUsuario, nombreUsuario);
    }
    
    /*** SECCIONES ***/
    public List<Seccion> obtenerSecciones() {
        return gs.obtenerSecciones();
    }
    
    /*** PRODUCTOS ***/
    public List<Producto> obtenerProductosSeccion(String nombreSeccion) {
        return gp.obtenerProductosSeccion(nombreSeccion);
    }
    
    /*** RESENAS ***/
    public List<Resena> obtenerResenas(String idProducto){
        return gr.obtenerResenas(idProducto);
    }
    
    /*** INCIDENCIAS ***/
    public void insertarIncidencia(Incidencia i) {
        gi.insertarIncidencia(i);
    }
    
    /*** PEDIDOS ***/
    public List<Pedido> consultarPedidos(String idUsuario, String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        return gpe.consultarPedidos(idUsuario, idPedido, fechaEntrega, fechaPedido);
    }
    
    public List<Pedido> consultarPedidos(String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        return gpe.consultarPedidos(idPedido, fechaEntrega, fechaPedido);
    }
    
    public void cancelarPedido(String idPedido) {
        gpe.cancelarPedido(idPedido);
    }
    
//    public List<Producto> obtenerProductosCarrito() {
//        return carrito.getProductos();
//    }
//
//    
//    public void vaciarCarrito(){
//        this.carrito.vaciarCarrito();
//    }
//    
//    public void anadirProductoAlCarrito(Producto p){
//        this.carrito.anadirProductoAlCarrito(p);
//    }
    public void iniciarVCarrito() {
        fgui.iniciarVCarrito();
    }

    public void anadirProductoAlCarrito(Producto p) {
        carrito.anadirProducto(p);
    }

    public void vaciarCarrito() {
        carrito.vaciar();
    }
    public Map<Producto, Integer> getCarrito() {
        return carrito.getProductos();  // Retorna el mapa de productos del carrito
    }
    public void insertarPedido(Map<Producto, Integer> carrito, String direccion, Usuario usuario) {
        gpe.insertarPedido(carrito, direccion, usuario); 
    }
    
    public void actualizarPedido(String idPedido, Date sqlFechaEntrega) {
        gpe.actualizarPedido(idPedido, sqlFechaEntrega);
    }
    
    public void iniciarVPedir() {
        fgui.iniciarVPedir();
    }
    
    public List<Factura> obtenerFacturas() {
        return gf.obtenerFacturas();
    }

    public List<Factura> consultarFacturas(String idFactura) {
        return gf.consultarFacturas(idFactura);
    }

    public void iniciarVGestionPedidos() {
        fgui.iniciarVGestionPedidos();
    }
}
