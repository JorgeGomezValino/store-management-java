/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.FachadaAplicacion;
import aplicacion.TiposDatos.Pedido;
import aplicacion.TiposDatos.Producto;
import aplicacion.TiposDatos.TiposUsuarios.Usuario;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author alumnogreibd
 */
public class DAOPedidos extends AbstractDAO {
    
    public DAOPedidos(Connection conexion, FachadaAplicacion fa){
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    public void insertarPedido(Map<Producto, Integer> carrito, String direccion, Usuario usuario) {
        Connection con = null;
        PreparedStatement pstPedido = null;
        PreparedStatement pstProductoPedido = null;

        try {
            con = this.getConexion();
            con.setAutoCommit(false); // Empezamos transacción

            // 1. Insertar el pedido
            String idPedido = generarIdPedido(con); 
            java.sql.Date fechaPedido = new java.sql.Date(System.currentTimeMillis());

            pstPedido = con.prepareStatement(
                "INSERT INTO pedido (id_pedido, fecha_pedido, id_cliente) VALUES (?, ?, ?)"
            );
            pstPedido.setString(1, idPedido);
            pstPedido.setDate(2, fechaPedido);
            pstPedido.setString(3, usuario.getIdUsuario());
            pstPedido.executeUpdate();

            // 2. Insertar productos del carrito
            pstProductoPedido = con.prepareStatement(
                "INSERT INTO producto_pedido (id_producto, id_pedido, cantidad) VALUES (?, ?, ?)"
            );

            for (Map.Entry<Producto, Integer> entrada : carrito.entrySet()) {
                Producto prod = entrada.getKey();
                Integer cantidad = entrada.getValue();

                pstProductoPedido.setString(1, prod.getId());
                pstProductoPedido.setString(2, idPedido);
                pstProductoPedido.setInt(3, cantidad);
                pstProductoPedido.executeUpdate(); // Puede lanzar excepción si no hay stock (trigger)
            }

            con.commit();

        } catch (SQLException ex) {
            String msgEx = "DAOPedidos.insertarPedido(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
            
            if (con != null) {
                try {
                    con.rollback(); // En caso de error, deshacemos todo
                } catch (SQLException rollbackEx) {
                    String msgRollbackEx = "DAOPedidos.insertarPedido(): " + rollbackEx.getMessage();
                    System.out.println(msgRollbackEx);
                    this.getFachadaAplicacion().mostrarExcepcion(msgRollbackEx);
                }
            }
            throw new RuntimeException(msgEx);
        } finally {
            try {
                if (pstProductoPedido != null) pstProductoPedido.close();
                if (pstPedido != null) pstPedido.close();
                if (con != null) con.setAutoCommit(true); // Restauramos estado
            } catch (SQLException cleanEx) {
                    String msgCleanEx = "DAOPedidos.insertarPedido(): " + cleanEx.getMessage();
                    System.out.println(msgCleanEx);
                    this.getFachadaAplicacion().mostrarExcepcion(msgCleanEx);
            }
        }
    }
    
    private String generarIdPedido(Connection con) throws SQLException {
        String consulta = "SELECT id_pedido FROM pedido ORDER BY id_pedido DESC LIMIT 1";
        try (PreparedStatement stm = con.prepareStatement(consulta);
             ResultSet rs = stm.executeQuery()) {

            if (rs.next()) {
                String ultimoId = rs.getString("id_pedido");
                // Extraer la parte numérica del ID (sin el prefijo 'ped')
                int numeroUltimoId = Integer.parseInt(ultimoId.substring(3));
                int siguiente = numeroUltimoId + 1;
                // Generar el siguiente ID con el formato 'ped001', 'ped002', ...
                return String.format("ped%03d", siguiente);
            } else {
                // Si no hay pedidos, comenzamos con 'ped001'
                return "ped001";
            }
        }
    }

    public List<Pedido> consultarPedidos(String idUsuario, String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        List<Pedido> resultado = new java.util.ArrayList<Pedido>();
        Connection con;
        PreparedStatement stm = null;
        ResultSet rs;
        
        con = this.getConexion();
        
        StringBuilder consulta = new StringBuilder("SELECT id_pedido, fecha_entrega, fecha_pedido, id_cliente, id_repartidor " +
                                                   "FROM pedido AS p " +
                                                   "WHERE id_cliente = ? " +
                                                   "AND id_pedido LIKE ? ");
    
        // Variables para almacenar las fechas convertidas
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Formato correcto

        // Añadir condiciones a la consulta según las fechas convertidas
        if (fechaEntrega != null) {
            consulta.append("AND fecha_entrega = ? ");
        }
        if (fechaPedido != null) {
            consulta.append("AND fecha_pedido = ? ");
        }

        consulta.append("ORDER BY id_pedido");

        try {
            stm = con.prepareStatement(consulta.toString());
            
            int paramIndex = 1; // Índice del parámetro en el PreparedStatement
            stm.setString(paramIndex++, idUsuario);
            stm.setString(paramIndex++, "%" + idPedido + "%");

            if (fechaEntrega != null) {
                stm.setDate(paramIndex++, fechaEntrega);
            }
            if (fechaPedido != null) {
                stm.setDate(paramIndex++, fechaPedido);
            }
            
            rs = stm.executeQuery();
            
            while (rs.next()) {
                Pedido pedidoActual = new Pedido(rs.getString("id_pedido"),
                                                rs.getDate("fecha_entrega"),
                                                rs.getDate("fecha_pedido"),
                                                rs.getString("id_cliente"),
                                                rs.getString("id_repartidor"));
                
                resultado.add(pedidoActual);
            }

        } catch (SQLException ex) {
            String msgEx = "DAOPedidos.consultarPedidos(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        } finally {
            try {
                stm.close();
            } catch (SQLException closeEx) {
                String msgCloseEx = "DAOPedidos.consultarPedidos(): " + closeEx.getMessage();
                System.out.println(msgCloseEx);
                this.getFachadaAplicacion().mostrarExcepcion(msgCloseEx);
            }
        }
        return resultado;
    }
    
    public List<Pedido> consultarPedidos(String idPedido, java.sql.Date fechaEntrega, java.sql.Date fechaPedido) {
        List<Pedido> resultado = new java.util.ArrayList<Pedido>();
        Connection con;
        PreparedStatement stm = null;
        ResultSet rs;
        
        con = this.getConexion();
        
        StringBuilder consulta = new StringBuilder("SELECT id_pedido, fecha_entrega, fecha_pedido, id_cliente, id_repartidor " +
                                                   "FROM pedido AS p " +
                                                   "WHERE id_pedido LIKE ? ");
    
        // Variables para almacenar las fechas convertidas
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Formato correcto

        // Añadir condiciones a la consulta según las fechas convertidas
        if (fechaEntrega != null) {
            consulta.append("AND fecha_entrega = ? ");
        }
        if (fechaPedido != null) {
            consulta.append("AND fecha_pedido = ? ");
        }

        consulta.append("ORDER BY id_pedido");

        try {
            stm = con.prepareStatement(consulta.toString());
            
            int paramIndex = 1; // Índice del parámetro en el PreparedStatement
            stm.setString(paramIndex++, "%" + idPedido + "%");

            if (fechaEntrega != null) {
                stm.setDate(paramIndex++, fechaEntrega);
            }
            if (fechaPedido != null) {
                stm.setDate(paramIndex++, fechaPedido);
            }
            
            rs = stm.executeQuery();
            
            while (rs.next()) {
                Pedido pedidoActual = new Pedido(rs.getString("id_pedido"),
                                                rs.getDate("fecha_entrega"),
                                                rs.getDate("fecha_pedido"),
                                                rs.getString("id_cliente"),
                                                rs.getString("id_repartidor"));
                
                resultado.add(pedidoActual);
            }

        } catch (SQLException ex) {
            String msgEx = "DAOPedidos.consultarPedidos(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        } finally {
            try {
                stm.close();
            } catch (SQLException closeEx) {
                String msgCloseEx = "DAOPedidos.consultarPedidos(): " + closeEx.getMessage();
                System.out.println(msgCloseEx);
                this.getFachadaAplicacion().mostrarExcepcion(msgCloseEx);
            }
        }
        return resultado;
    }
    
    // Método para eliminar un pedido de la base de datos
    public void eliminarPedido(String idPedido) {
        Connection con;
        PreparedStatement stm=null;

        con = super.getConexion();

        try {
            stm = con.prepareStatement(
                "DELETE FROM pedido "+
                "WHERE id_pedido = ?"
            );
            stm.setString(1, idPedido);
            stm.executeUpdate();
        } catch (SQLException ex){
            String msgEx = "DAOPedidos.eliminarPedido(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        } finally {
            try {
                stm.close();
            } catch (SQLException closeEx) {
                String msgCloseEx = "DAOPedidos.eliminarPedido(): " + closeEx.getMessage();
                System.out.println(msgCloseEx);
                this.getFachadaAplicacion().mostrarExcepcion(msgCloseEx);
            }
        }
    }

    void actualizarPedido(String idPedido, Date sqlFechaEntrega) {
        Connection con = this.getConexion();
        String stmtxt = "UPDATE pedido " +
                        "SET fecha_entrega = ? " +
                        "WHERE id_pedido = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setDate(1, sqlFechaEntrega);
            stm.setString(2, idPedido);
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msg = "DAOPedidos.actualizarPedido(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
    }
}
