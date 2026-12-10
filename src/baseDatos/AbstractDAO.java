/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package baseDatos;

import java.sql.SQLException;

/**
 *
 * @author basesdatos
 */
public abstract class AbstractDAO {
    private aplicacion.FachadaAplicacion fa;
    private java.sql.Connection conexion;
   
    protected java.sql.Connection getConexion(){
        return this.conexion;
    }
    
    protected void setConexion(java.sql.Connection conexion){
        this.conexion=conexion;
    }
   
    protected void setFachadaAplicacion(aplicacion.FachadaAplicacion fa){
        this.fa=fa;
    }
   
    protected aplicacion.FachadaAplicacion getFachadaAplicacion(){
        return fa;
    }

    protected void cerrarSeguro(java.sql.Statement st){
        try {
            if (st!=null) st.close();
        } catch (SQLException ex){
            String msgEx = "AbstractDAO.cerrarSeguro(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        }
    }
}
