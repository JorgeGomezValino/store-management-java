/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import aplicacion.TiposDatos.Seccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class DAOSecciones extends AbstractDAO {
    
    public DAOSecciones(Connection conexion, FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public List<Seccion> obtenerSecciones() {
        List<Seccion> resultado = new ArrayList<Seccion>();
        Connection con;
        PreparedStatement stm = null;
        ResultSet rs;

        con = super.getConexion();
        String consulta = "SELECT nombre FROM seccion ORDER BY nombre";
        
        try {
            stm = con.prepareStatement(consulta);
            rs = stm.executeQuery();

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                resultado.add(new Seccion(nombre));
            }
        } catch (SQLException ex) {
            String msgEx = "DAOSecciones.obtenerSecciones(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        } finally {
            try {
                if (stm != null) stm.close();
            } catch (SQLException closeEx) {
                String msgCloseEx = "DAOResenas.obtenerSecciones(): " + closeEx.getMessage();
                System.out.println(msgCloseEx);
                this.getFachadaAplicacion().mostrarExcepcion(msgCloseEx);
            }
        }

        return resultado;
    }
}
