/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion.TiposDatos;

import java.util.Date;
import aplicacion.TiposDatos.TiposUsuarios.Cliente;
import aplicacion.TiposDatos.TiposUsuarios.Repartidor;

/**
 *
 * @author alumnogreibd
 */
public class Pedido {
    //ATRIBUTOS
    private String idPedido;
    private Date fechaEntrega;
    private Date fechaPedido;
    private String cliente;
    private String repartidor;
    
    //CONSTRUCTOR
    public Pedido(String idPedido, Date fechaEntrega, Date fechaPedido, String cliente, String repartidor) {
        this.idPedido = idPedido;
        this.fechaEntrega = fechaEntrega;
        this.fechaPedido = fechaPedido;
        this.cliente = cliente;
        this.repartidor = repartidor;
    }
    
    //GETTERS
    public String getIdPedido() { return idPedido; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public Date getFechaPedido() { return fechaPedido; }
    public String getCliente() { return cliente; }
    public String getRepartidor() { return repartidor; }

    //SETTERS
    public void setId_pedido(String id_pedido) { this.idPedido = id_pedido; }
    public void setFechaEntrega(Date fechaEntrega) { this.fechaEntrega = fechaEntrega; }
    public void setFechaPedido(Date fechaPedido) { this.fechaPedido = fechaPedido; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public void setRepartidor(String repartidor) { this.repartidor = repartidor; }
}
