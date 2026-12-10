/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import aplicacion.TiposDatos.Seccion;
import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class GestionSecciones {
    FachadaBaseDatos fbd;
    FachadaGui fgui;

    public GestionSecciones(FachadaGui fgui, FachadaBaseDatos fbd) {
        this.fbd = fbd;
        this.fgui = fgui;
    }

    public List<Seccion> obtenerSecciones() {
        return fbd.obtenerSecciones();
    }
}