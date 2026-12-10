/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import aplicacion.TiposDatos.Producto;
import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class GestionProductos {
    FachadaGui fgui;
    FachadaBaseDatos fbd;
    
    public GestionProductos(FachadaGui fgui, FachadaBaseDatos fbd) {
        this.fgui = fgui;
        this.fbd = fbd;
    }
    
    public List<Producto> obtenerProductosSeccion(String nombreSeccion) {
        return fbd.obtenerProductosSeccion(nombreSeccion);
    }
}

