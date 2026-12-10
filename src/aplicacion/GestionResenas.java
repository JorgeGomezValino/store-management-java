/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import aplicacion.TiposDatos.Resena;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class GestionResenas {
    
    FachadaBaseDatos fbd;
    FachadaGui fgui;

    public GestionResenas(FachadaGui fgui, FachadaBaseDatos fbd) {
        this.fbd = fbd;
        this.fgui = fgui;
    }
    
    public List<Resena> obtenerResenas(String idProducto){
        return fbd.obtenerResenas(idProducto);
    }
}
