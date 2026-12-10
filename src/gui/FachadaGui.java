/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import aplicacion.TiposDatos.Producto;
import aplicacion.TiposDatos.Seccion;

/**
 *
 * @author alumno
 */
public class FachadaGui {
    
    aplicacion.FachadaAplicacion faplicacion;
    VPrincipal vprincipal;
    VPerfil vpedir;
    
    public FachadaGui(aplicacion.FachadaAplicacion fa) {
        this.faplicacion = fa;
        this.vprincipal = new VPrincipal(fa);
        this.vprincipal.setLocationRelativeTo(null);
    } 
    
    public void iniciarVPrincipal(){
        vprincipal.setLocationRelativeTo(null);
        vprincipal.setVisible(true);
    }
    
    public void actualizarVPrincipal() {
        vprincipal.actualizarMenus();
    }
    
    public void iniciarVInicioSesion() {
        VInicioSesion vis;
        
        vis = new VInicioSesion(vprincipal, true, faplicacion);
        vis.setLocationRelativeTo(null);
        vis.setVisible(true);
    }
    
    public void iniciarVPerfil() {
        vpedir = new VPerfil(vprincipal, true, faplicacion);
        vpedir.setLocationRelativeTo(null);
        vpedir.setVisible(true);
    }
    
    public void actualizarVPerfil() {
        vpedir.actualizarCampos();
    }
    
    public void iniciarVCambioContrasena() {
        VCambioContrasena vcc;
        
        vcc = new VCambioContrasena(vprincipal, true, faplicacion);
        vcc.setLocationRelativeTo(null);
        vcc.setVisible(true);
    }
    
    public void iniciarVRegistroUsuario() {
        VRegistroUsuario vru;
        
        vru = new VRegistroUsuario(vprincipal, true, faplicacion);
        vru.setLocationRelativeTo(null);
        vru.setVisible(true);
    }
    
    public void iniciarVSecciones() {
        VSecciones vs;
        
        vs = new VSecciones(vprincipal, true, faplicacion);
        vs.setLocationRelativeTo(null);
        vs.setVisible(true);
    }
    
    public void iniciarVProductosSeccion(Seccion seccionSeleccionada) {
        VProductosSeccion vprs;
        
        vprs = new VProductosSeccion(vprincipal, true, faplicacion, seccionSeleccionada);
        vprs.setLocationRelativeTo(null);
        vprs.setVisible(true);
    }
    
    public void iniciarVProducto(Producto productoSeleccionado) {
        VProducto vpr;
        
        vpr = new VProducto(vprincipal, true, faplicacion, productoSeleccionado);
        vpr.setLocationRelativeTo(null);
        vpr.setVisible(true);
    }
    
    public void iniciarVIncidencias() {
        VIncidencias vi;
        
        vi = new VIncidencias(vprincipal, true, faplicacion);
        vi.setLocationRelativeTo(null);
        vi.setVisible(true);
    }
    
    public void iniciarVPedidos() {
        VPedidos vpd;
        
        vpd = new VPedidos(vprincipal, true, faplicacion);
        vpd.setLocationRelativeTo(null);
        vpd.setVisible(true);
    }
    
    public void iniciarVAdministracion() {
        VAdministracion va;
        
        va = new VAdministracion(vprincipal, true, faplicacion);
        va.setLocationRelativeTo(null);
        va.setVisible(true);
    }
    
    public void iniciarVAdministradores() {
        VAdministradores vad;
        
        vad = new VAdministradores(vprincipal, true, faplicacion);
        vad.setLocationRelativeTo(null);
        vad.setVisible(true);
    }
    
    public void mostrarExcepcion(String txtExcepcion) {
        VAviso va;
       
        va = new VAviso(vprincipal, true, txtExcepcion, "Error", true);
        va.setLocationRelativeTo(null);
        va.setVisible(true);
    }
    
    public void mostrarMensaje(String texto, String titulo, boolean error) {
        VAviso va;
       
        va = new VAviso(vprincipal, true, texto, titulo, error);
        va.setLocationRelativeTo(null);
        va.setVisible(true);
    }
    
    public void iniciarVCarrito() {
        VCarrito vc;
        
        vc = new VCarrito(vprincipal, true, faplicacion); 
        vc.setLocationRelativeTo(null);
        vc.setVisible(true);
    }
    
    public void iniciarVPedir() {
        VPedir vpe;
        
        vpe = new VPedir(vprincipal, true, faplicacion); 
        vpe.setLocationRelativeTo(null);
        vpe.setVisible(true);
    }

    public void iniciarVClientes() {
        VClientes vcl;
        
        vcl = new VClientes(vprincipal, true, faplicacion); 
        vcl.setLocationRelativeTo(null);
        vcl.setVisible(true);
    }
    
    public void iniciarVFacturas() {
        VFacturas vf;
        
        vf = new VFacturas(vprincipal, true, faplicacion); 
        vf.setLocationRelativeTo(null);
        vf.setVisible(true);
    }

    public void iniciarVGestionPedidos() {
        VGestionPedidos vgp;
        
        vgp = new VGestionPedidos(vprincipal, true, faplicacion); 
        vgp.setLocationRelativeTo(null);
        vgp.setVisible(true);
    }
}
