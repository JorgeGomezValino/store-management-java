/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baseDatos;

import aplicacion.TiposDatos.TiposUsuarios.Usuario;
import aplicacion.TiposDatos.TiposUsuarios.Cliente;
import aplicacion.TiposDatos.TiposUsuarios.Administrador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// import aplicacion.TiposUsuarios.*;

import aplicacion.FachadaAplicacion;

import java.time.LocalDate;
import java.time.LocalTime;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alumnogreibd
 */
public class DAOUsuarios extends AbstractDAO {
    
    public DAOUsuarios(Connection conexion, FachadaAplicacion fa) {
        super.setConexion(conexion);
        super.setFachadaAplicacion(fa);
    }
    
    // Método para hashear la contraseña de entrada usando la función crypt
    // usando la sal de la contraseña de la base de datos (que está hasheada)
    private String hashPassword(String contrasena, String hashGuardado) {
        String resultado = null;
        Connection con = this.getConexion();
        String stmtxt = "SELECT crypt(?, ?)";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            String salt = hashGuardado.substring(0, 29); //Extrae la sal del hash guardado
            stm.setString(1, contrasena);
            stm.setString(2, salt);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    resultado = rs.getString(1); //Devuelve la contraseña hasheada
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.hashPassword(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }

        return resultado; //Devuelve el hash de la contraseña
    }
    
    // Método para comprobar si la id y password son correctos
    public boolean comprobarAutenticacion(String idUsuario, String contrasena) {
        boolean resultado = false;
        Connection con = this.getConexion();
        String stmtxt = "SELECT contrasenha " +
                        "FROM usuario AS u " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, idUsuario);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    String storedPasswordHash = rs.getString("contrasenha");

                    // Hashea la contraseña de entrada
                    String hashedInputPassword = hashPassword(contrasena, storedPasswordHash);

                    // Compara el hash almacenado con el hash de la contraseña de entrada
                    // Funciona igual si la contraseña no está hasheada
                    resultado = storedPasswordHash.equals(hashedInputPassword) || storedPasswordHash.equals(contrasena);
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.comprobarAutenticacion(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }

        return resultado;
    }
    
    // Método para comprobar si un usuario con esa id existe
    public boolean existeUsuario(String idUsuario) {
        boolean resultado = false;
        Connection con = this.getConexion();
        String stmtxt = "SELECT COUNT(*) AS total " +
                        "FROM usuario AS u " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, idUsuario);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total");
                    resultado = (total > 0); // Si el total es mayor que 0, el usuario existe
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.existeUsuario(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }

        return resultado;
    }
    
    // Método para insertar un nuevo usuario en la base de datos
    public void insertarUsuario(Usuario usuario) {
        Connection con = this.getConexion();
        String stmtxt = "INSERT INTO usuario (id_usuario, nombre_usuario, contrasenha, direccion) " +
                        "VALUES (?, ?, ?, ?)";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, usuario.getIdUsuario());
            stm.setString(2, usuario.getNombreUsuario());
            stm.setString(3, usuario.getContrasena());
            stm.setString(4, usuario.getDireccion());
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.insertarUsuario(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
    }
    
    // Método para obtener de la base de datos el usuario con la id especificada
    public Usuario obtenerUsuario(String idUsuario) {
        Usuario resultado = null;
        Connection con = this.getConexion();
        String stmtxt = "SELECT id_usuario, nombre_usuario, contrasenha, direccion " +
                        "FROM usuario as u " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, idUsuario);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    resultado = new Usuario(
                        rs.getString("id_usuario"),
                        rs.getString("nombre_usuario"),
                        rs.getString("contrasenha"),
                        rs.getString("direccion")
                    );
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.obtenerUsuario(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
        return resultado;
    }
    
    // Método para actualizar todos los atributos de un usuario de la base de datos
    public void actualizarUsuario(Usuario usuario) {
        Connection con = this.getConexion();
        Usuario usuarioOriginal = obtenerUsuario(usuario.getIdUsuario());
        String stmtxt = "UPDATE usuario " +
                        "SET nombre_usuario = ? ";
        if (!usuarioOriginal.getContrasena().equals(usuario.getContrasena())) {
            stmtxt += ", contrasenha = ? ";
        }
        stmtxt += ", direccion = ? " +
                  "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            int paramIndex = 1; // Índice del parámetro en el PreparedStatement
            stm.setString(paramIndex++, usuario.getNombreUsuario());
            if (!usuarioOriginal.getContrasena().equals(usuario.getContrasena())) {
                stm.setString(paramIndex++, usuario.getContrasena());
            }
            stm.setString(paramIndex++, usuario.getDireccion());
            stm.setString(paramIndex++, usuario.getIdUsuario());
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.actualizarUsuario(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
    }

    // Método para actualizar la contraseña de un usuario de la base de datos
    public void actualizarUsuarioContrasena(Usuario usuario) {
        Connection con = this.getConexion();
        String stmtxt = "UPDATE usuario " +
                        "SET contrasenha = ? " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, usuario.getContrasena());
            stm.setString(2, usuario.getIdUsuario());
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.actualizarUsuarioContrasena(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
    }

    // Método para actualizar el nombre y direccion de un usuario de la base de datos
    public void actualizarUsuarioNombreYDireccion(Usuario usuario) {
        Connection con = this.getConexion();
        String stmtxt = "UPDATE usuario " +
                        "SET nombre_usuario = ?, direccion = ? " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, usuario.getNombreUsuario());
            stm.setString(2, usuario.getDireccion());
            stm.setString(3, usuario.getIdUsuario());
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.actualizarUsuarioNombreYDireccion(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
    }

    // Método para contar el número de pedidos de un cliente específico donde la fecha de entrega es null
    public int contarPedidosSinEntrega(String idUsuario) {
        int contador = 0;
        Connection con = this.getConexion();
        String stmtxt = "SELECT COUNT(*) AS total " +
                        "FROM pedido as p " +
                        "WHERE id_cliente = ? AND fecha_entrega IS NULL";
        
        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, idUsuario);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    contador = rs.getInt("total");
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.contarPedidosSinEntrega(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
        return contador;
    }

    // Método para eliminar un usuario de la base de datos
    public void eliminarUsuario(String idUsuario) {
        Connection con = this.getConexion();
        String stmtxt = "DELETE FROM usuario " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, idUsuario);
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.eliminarUsuario(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
    }
    
    // Método para comprobar si un usuario con esa id es cliente
    public boolean esCliente(String idUsuario) {
        boolean resultado = false;
        Connection con = this.getConexion();
        String stmtxt = "SELECT COUNT(*) AS total " +
                        "FROM cliente AS c " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, idUsuario);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total");
                    resultado = (total > 0); // Si el total es mayor que 0, el usuario existe
                }
            }
        } catch (SQLException ex) {

            String msg = "DAOUsuarios.esUsuarioCliente(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }

        return resultado;
    }

    // Método para comprobar si un usuario con esa id es administrador
    public boolean esAdministrador(String idUsuario) {
        boolean resultado = false;
        Connection con = this.getConexion();
        String stmtxt = "SELECT COUNT(*) AS total " +
                        "FROM administrador AS a " +
                        "WHERE id_usuario = ?";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, idUsuario);

            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total");
                    resultado = (total > 0); // Si el total es mayor que 0, el usuario existe
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.esUsuarioAdministrador(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }

        return resultado;
    }
    
    // Método para insertar un usuario en la tabla de administrador
    public void insertarAdministrador(Administrador administrador) {
        Connection con = this.getConexion();
        String stmtxt = "INSERT INTO administrador (id_usuario) " +
                        "VALUES (?)";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, administrador.getIdUsuario());
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msgEx = "DAOUsuarios.insertarAdministrador(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);
        }
    }
    
    // Método para insertar un nuevo usuario y un administrador en la base de datos
    public void insertarUsuarioYAdministrador(Administrador administrador) {
        Connection con = this.getConexion();

        String stmtxtUsuario = "INSERT INTO usuario (id_usuario, nombre_usuario, contrasenha, direccion) " +
                             "VALUES (?, ?, ?, ?)";
        String stmtxtAdministrador = "INSERT INTO administrador (id_usuario) " +
                                   "VALUES (?)";

        try {
            con.setAutoCommit(false);

            try (PreparedStatement stmUsuario = con.prepareStatement(stmtxtUsuario)) {
                stmUsuario.setString(1, administrador.getIdUsuario());
                stmUsuario.setString(2, administrador.getNombreUsuario());
                stmUsuario.setString(3, administrador.getContrasena());
                stmUsuario.setString(4, administrador.getDireccion());
                stmUsuario.executeUpdate();
            }

            try (PreparedStatement stmAdministrador = con.prepareStatement(stmtxtAdministrador)) {
                stmAdministrador.setString(1, administrador.getIdUsuario());
                stmAdministrador.executeUpdate();
            }

            con.commit();
        } catch (SQLException ex) {
            String msgEx = "DAOUsuarios.insertarUsuarioYAdministrador(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackEx) {
                    String msgRollbackEx = "DAOUsuarios.insertarUsuarioYAdministrador(): " + rollbackEx.getMessage();
                    System.out.println(msgRollbackEx);
                    this.getFachadaAplicacion().mostrarExcepcion(msgRollbackEx);
                }
            }
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                }
            } catch (SQLException autocommitEx) {
                String msgAutocommitEx = "DAOUsuarios.insertarUsuarioYAdministrador(): " + autocommitEx.getMessage();
                System.out.println(msgAutocommitEx);
                this.getFachadaAplicacion().mostrarExcepcion(msgAutocommitEx);
            }
        }
    }
    
    // Método para insertar un usuario y cliente en la base de datos
    public void insertarCliente(Cliente cliente) {
        Connection con = this.getConexion();
        String stmtxt = "INSERT INTO cliente (id_usuario) " +
                        "VALUES (?)";

        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, cliente.getIdUsuario());
            stm.executeUpdate();
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.insertarCliente(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
    }
    
    // Método para insertar un nuevo usuario y administrador en la base de datos
    public void insertarUsuarioYCliente(Cliente cliente) {
        Connection con = this.getConexion();

        String stmtxtUsuario = "INSERT INTO usuario (id_usuario, nombre_usuario, contrasenha, direccion) " +
                             "VALUES (?, ?, ?, ?)";
        String stmtxtCliente = "INSERT INTO cliente (id_usuario) " +
                                   "VALUES (?)";
        
        try {
            con.setAutoCommit(false);

            try (PreparedStatement stmUsuario = con.prepareStatement(stmtxtUsuario)) {
                stmUsuario.setString(1, cliente.getIdUsuario());
                stmUsuario.setString(2, cliente.getNombreUsuario());
                stmUsuario.setString(3, cliente.getContrasena());
                stmUsuario.setString(4, cliente.getDireccion());
                stmUsuario.executeUpdate();
            }

            try (PreparedStatement stmCliente = con.prepareStatement(stmtxtCliente)) {
                stmCliente.setString(1, cliente.getIdUsuario());
                stmCliente.executeUpdate();
            }

            con.commit();
        } catch (SQLException ex) {
            String msgEx = "DAOUsuarios.insertarUsuarioYCliente(): " + ex.getMessage();
            System.out.println(msgEx);
            this.getFachadaAplicacion().mostrarExcepcion(msgEx);

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackEx) {
                    String msgRollbackEx = "DAOUsuarios.insertarUsuarioYCliente(): " + rollbackEx.getMessage();
                    System.out.println(msgRollbackEx);
                    this.getFachadaAplicacion().mostrarExcepcion(msgRollbackEx);
                }
            }
        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                }
            } catch (SQLException autocommitEx) {
                String msgAutocommitEx = "DAOUsuarios.insertarUsuarioYCliente(): " + autocommitEx.getMessage();
                System.out.println(msgAutocommitEx);
                this.getFachadaAplicacion().mostrarExcepcion(msgAutocommitEx);
            }
        }
    }
    
    // Método para obtener una lista de administradores
    public List<Administrador> consultarAdministradores(String idUsuario, String nombreUsuario) {
        List<Administrador> administradores = new java.util.ArrayList<Administrador>();
        Connection con = this.getConexion();
        String stmtxt = "SELECT * " +
                        "FROM usuario AS u " +
                        "WHERE id_usuario LIKE ? " +
                        "AND nombre_usuario LIKE ?";
        
        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, "%" + idUsuario + "%");
            stm.setString(2, "%" + nombreUsuario + "%");
            
            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    Administrador administrador = new Administrador(
                        rs.getString("id_usuario"),
                        rs.getString("nombre_usuario"),
                        rs.getString("contrasenha"),
                        rs.getString("direccion")
                    );
                    
                    if (this.esAdministrador(administrador.getIdUsuario())) {
                        administradores.add(administrador);
                    }
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.obtenerAdministradores(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
        
        return administradores;
    }
    
    // Método para obtener una lista de clientes
    public List<Cliente> consultarClientes(String idUsuario, String nombreUsuario) {
        List<Cliente> clientes = new java.util.ArrayList<Cliente>();
        Connection con = this.getConexion();
        String stmtxt = "SELECT * " +
                        "FROM usuario AS u " +
                        "WHERE id_usuario LIKE ? " +
                        "AND nombre_usuario LIKE ?";
        
        try (PreparedStatement stm = con.prepareStatement(stmtxt)) {
            stm.setString(1, "%" + idUsuario + "%");
            stm.setString(2, "%" + nombreUsuario + "%");
            
            try (ResultSet rs = stm.executeQuery()) {
                while (rs.next()) {
                    Cliente cliente = new Cliente(
                        rs.getString("id_usuario"),
                        rs.getString("nombre_usuario"),
                        rs.getString("contrasenha"),
                        rs.getString("direccion")
                    );
                    
                    if (this.esCliente(cliente.getIdUsuario())) {
                        clientes.add(cliente);
                    }
                }
            }
        } catch (SQLException ex) {
            String msg = "DAOUsuarios.obtenerClientes(): " + ex.getMessage();
            System.out.println(msg);
            this.getFachadaAplicacion().mostrarExcepcion(msg);
        }
        
        return clientes;
    }
}
