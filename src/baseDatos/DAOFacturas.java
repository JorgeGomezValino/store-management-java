/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import aplicacion.TiposDatos.Factura;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

/**
 *
 * @author alumnogreibd
 */
public class DAOFacturas extends AbstractDAO {

    public DAOFacturas(Connection conexion, FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }

    public List<Factura> obtenerFacturas()  {
        
        Connection conexion = this.getConexion();

        
        List<Factura> listaFacturas = new ArrayList<>();
        String sql = "SELECT fecha, importe, id_pedido " +
                     "FROM facturas";

        try (PreparedStatement stmt = conexion.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String idPedido = rs.getString("id_pedido");
                Date fecha = rs.getDate("fecha");
                float importe = rs.getFloat("importe");

                Factura factura = new Factura(idPedido, fecha, importe);
                listaFacturas.add(factura);
            }
        }catch (SQLException ex) {
            String msgEx = "DAOFacturas.obtenerFacturas(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        }

        return listaFacturas;
    }
    
    // Método para obtener una lista de facturas
    public List<Factura> consultarFacturas(String idFactura) {
        List<Factura> facturas = new java.util.ArrayList<Factura>();
        Connection con = this.getConexion();
        String stmtxt = "SELECT * " +
                        "FROM facturas AS f " +
                        "WHERE id_pedido LIKE ?";
        
        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, "%" + idFactura + "%");
            
            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    Factura factura = new Factura(
                        rs.getString("id_pedido"),
                        rs.getDate("fecha"),
                        rs.getFloat("importe")
                    );
                    
                    facturas.add(factura);
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.obtenerClientes(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
        
        return facturas;
    }

}

