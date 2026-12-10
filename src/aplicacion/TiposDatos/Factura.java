/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package aplicacion.TiposDatos;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author alumnogreibd
 */
public class Factura {
    private String idPedido;
    private java.util.Date fecha;
    private float importe;
    
    public Factura(String idPedido, Date fecha, float importe) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.importe = importe;
    }

    // Getters
    public String getIdPedido() { return idPedido; }
    public Date getFecha() { return fecha; }
    public float getImporte() { return importe; }
}
