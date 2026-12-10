/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import aplicacion.TiposDatos.Producto;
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
public class DAOProductos extends AbstractDAO {
    
    public DAOProductos(Connection conexion, FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    public List<Producto> obtenerProductosSeccion(String nombreSeccion) {
        List<Producto> productos = new ArrayList<Producto>();
        Connection con;
        PreparedStatement stm = null;
        ResultSet rs;
        
        con = super.getConexion();
        String query = "SELECT id, nombre, precio, stock "+
                       "FROM producto "+
                       "WHERE nombre_seccion = ?";
        
        try {
            stm = con.prepareStatement(query);
            stm.setString(1, nombreSeccion);
            rs = stm.executeQuery();

            while (rs.next()) {
                Producto p = new Producto(
                    rs.getString("id"),
                    rs.getInt("stock"),
                    rs.getString("nombre"),
                    rs.getFloat("precio")
                );
                productos.add(p);
            }
        } catch (SQLException e) {
            String message = "DAOProductos: error en obtenerProductosSeccion(): " + e.getMessage();
            System.out.println(message);
            this.getFachadaAplicacion().mostrarExcepcion(message);
        } finally {
            try {
                if (stm != null) stm.close();
            } catch (SQLException e) {
                System.out.println("DAOProductos: imposible cerrar cursores");
            }
        }

        return productos;
    }
}
