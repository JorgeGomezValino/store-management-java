/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import aplicacion.TiposDatos.Factura;
import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.util.List;
import java.util.Date;

/**
 *
 * @author alumnogreibd
 */
public class GestionFacturas {
    FachadaBaseDatos fbd;
    FachadaGui fgui;

    public GestionFacturas(FachadaGui fgui, FachadaBaseDatos fbd) {
        this.fbd = fbd;
        this.fgui = fgui;
    }
    
    public List<Factura> obtenerFacturas() {
        return fbd.obtenerFacturas();
    }

    List<Factura> consultarFacturas(String idFactura) {
        return fbd.consultarFacturas(idFactura);
    }
}
