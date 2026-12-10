/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion;

import aplicacion.TiposDatos.Incidencia;
import baseDatos.FachadaBaseDatos;
import gui.FachadaGui;

/**
 *
 * @author alumnogreibd
 */
public class GestionIncidencias {
    private FachadaBaseDatos fbd;
    private FachadaGui fgui;

    public GestionIncidencias(FachadaGui fgui, FachadaBaseDatos fbd) {
        this.fbd = fbd;
        this.fgui = fgui;
    }

    public void insertarIncidencia(Incidencia i) {
        fbd.insertarIncidencia(i);
    }

}
