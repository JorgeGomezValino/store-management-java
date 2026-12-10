/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import aplicacion.TiposDatos.Producto;
import aplicacion.TiposDatos.Pedido;
import aplicacion.TiposDatos.TiposUsuarios.Usuario;
import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author alumnogreibd
 */
public class GestionPedidos {
    FachadaBaseDatos fbd;
    FachadaGui fgui;

    public GestionPedidos(FachadaGui fgui, FachadaBaseDatos fbd) {
        this.fbd = fbd;
        this.fgui = fgui;
    }

    public List<Pedido> consultarPedidos(String idUsuario, String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        return fbd.consultarPedidos(idUsuario, idPedido, fechaEntrega, fechaPedido);
    }
    
    public List<Pedido> consultarPedidos(String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        return fbd.consultarPedidos(idPedido, fechaEntrega, fechaPedido);
    }
    
    public void cancelarPedido(String idPedido) {
        fbd.cancelarPedido(idPedido);
    }
    
    public void insertarPedido(Map<Producto, Integer> carrito, String direccion, Usuario usuario) {
        fbd.insertarPedido(carrito, direccion, usuario);
    }

    void actualizarPedido(String idPedido, Date sqlFechaEntrega) {
        fbd.actualizarPedido(idPedido, sqlFechaEntrega);
    }
}