package aplicacion.TiposDatos.TiposUsuarios;

public class UsuarioAutenticado {
    
    private static Usuario usuario = null;

    public static Usuario getInstance() {
        return usuario;
    }

    public static void autenticar(Usuario u) throws UsuarioYaEstaAutenticadoException {
        if (usuario != null) {
            throw new UsuarioYaEstaAutenticadoException("Ya hay un usuario autenticado");
        } 
        else {
            usuario = u;
        }
    }

    public static void cerrarSesion(){
        usuario = null;
    } 
}
