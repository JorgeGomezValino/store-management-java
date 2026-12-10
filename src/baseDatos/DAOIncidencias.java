/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.TiposDatos.Incidencia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import aplicacion.FachadaAplicacion;
import java.sql.ResultSet;

/**
 *
 * @author alumnogreibd
 */
public class DAOIncidencias extends AbstractDAO {

    public DAOIncidencias(Connection con, FachadaAplicacion fa) {
        super.setConexion(con);
        super.setFachadaAplicacion(fa);
    }

    public void insertarIncidencia(Incidencia i) {
        Connection con = this.getConexion();
        
        String query = "INSERT INTO incidencia (id_incidencia, asunto, descripcion, id_usuario) "+
                       "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            con.setAutoCommit(false);
            
            i.setIdIncidencia(generarIdIncidencia(con));
            
            ps.setString(1, i.getIdIncidencia());
            ps.setString(2, i.getAsunto());
            ps.setString(3, i.getDescripcion());
            ps.setString(4, i.getIdUsuario());
            ps.executeUpdate();
            
            con.commit();
            this.getFachadaAplicacion().mostrarMensaje("Incidencia registrada correctamente.", "", false);
        } catch (SQLException ex) {
            String messageEx = "DAOIncidencias.insertarIncidencia(): " + ex.getMessage();
            System.out.println(messageEx);
            this.getFachadaAplicacion().mostrarExcepcion(messageEx);
            if (con != null) {
                try {
                    con.rollback(); // En caso de error, deshacemos todo
                } catch (SQLException rollbackEx) {
                    String messageRollbackEx = "DAOIncidencias.insertarIncidencia(): " + rollbackEx.getMessage();
                    System.out.println(messageRollbackEx);
                    this.getFachadaAplicacion().mostrarExcepcion(messageRollbackEx);
                }
            }
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                }
            } catch (SQLException autocommitEx) {
                String messageAutocommitEx = "DAOIncidencias.insertarIncidencia(): " + autocommitEx.getMessage();
                System.out.println(messageAutocommitEx);
                this.getFachadaAplicacion().mostrarExcepcion(messageAutocommitEx);
            }
        }
    }
    
    private String generarIdIncidencia(Connection con) throws SQLException {
        String consulta = "SELECT id_incidencia " +
                          "FROM incidencia " +
                          "ORDER BY id_incidencia DESC LIMIT 1";
        
        try (PreparedStatement stm = con.prepareStatement(consulta);
            ResultSet rs = stm.executeQuery()) {

            if (rs.next()) {
                String ultimoId = rs.getString("id_incidencia");
                // Extraer la parte numérica del ID (sin el prefijo 'inc')
                int numeroUltimoId = Integer.parseInt(ultimoId.substring(3));
                int siguiente = numeroUltimoId + 1;
                // Generar el siguiente ID con el formato 'inc001', 'inc002', ...
                return String.format("inc%03d", siguiente);
            } else {
                // Si no hay pedidos, comenzamos con 'inc001'
                return "inc001";
            }
        }
    }
}
