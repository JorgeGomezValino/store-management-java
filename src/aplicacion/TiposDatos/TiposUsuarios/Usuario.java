package aplicacion.TiposDatos.TiposUsuarios;

public class Usuario {
    //ATRIBUTOS
    private final String idUsuario;
    private String nombreUsuario;
    private String contrasena;
    private String direccion;    

    //CONSTRUCTOR
    public Usuario(String idUsuario, String nombreUsuario, String contrasena, String direccion) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.direccion = direccion;
    }

    //GETTERS
    public String getIdUsuario() { return idUsuario; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getContrasena() { return contrasena; }
    public String getDireccion() { return direccion; }
    
    //SETTERS
    public void setNombreUsuario(String nombreUsuario) { this.nombreUsuario = nombreUsuario; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
}
