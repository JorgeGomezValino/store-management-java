/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import aplicacion.TiposDatos.Producto;
import aplicacion.TiposDatos.Resena;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author alumnogreibd
 */
public class DAOResenas extends AbstractDAO {
    
    public DAOResenas(Connection conexion, FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    public List<Resena> obtenerResenas(String idProducto) {
        List<Resena> resenas = new ArrayList<Resena>();
        Connection con;
        PreparedStatement stm = null;
        ResultSet rs;
        
        con = super.getConexion();
        String query = "SELECT id, puntuacion, comentario, fecha, id_producto, id_usuario " +
                       "FROM resena "+
                       "WHERE id_producto = ? " +
                       "ORDER BY fecha";

        try {
            stm = con.prepareStatement(query);
            stm.setString(1, idProducto);
            rs = stm.executeQuery();
            
            while (rs.next()) {
                Resena r = new Resena(
                    rs.getString("id"),
                    rs.getInt("puntuacion"),
                    rs.getString("comentario"),
                    rs.getDate("fecha"),
                    rs.getString("id_producto"),
                    rs.getString("id_usuario")
                );
                
                resenas.add(r);
            }
        } catch (SQLException ex) {
            String msgEx = "DAOResenas.obtenerResenas(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        } finally {
            try {
                if (stm != null) stm.close();
            } catch (SQLException closeEx) {
                String msgCloseEx = "DAOResenas.obtenerResenas(): " + closeEx.getMessage();
                System.out.println(msgCloseEx);
                this.getFachadaAplicacion().mostrarExcepcion(msgCloseEx);
            }
        }

        return resenas;
    }
    
}
