/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this templateeeeeeeee
 */
package aplicacion.TiposDatos;

import aplicacion.TiposDatos.TiposUsuarios.Usuario;

/**
 *
 * @author alumnogreibd
 */
public class Incidencia {
    //ATRIBUTOS
    private String idIncidencia;
    private String asunto;
    private String descripcion;
    private String idUsuario;
    
    //CONSTRUCTOR
    public Incidencia(String idIncidencia, String asunto, String descripcion, String idUsuario) {
        this.idIncidencia = idIncidencia;
        this.asunto = asunto;
        this.descripcion = descripcion;
        this.idUsuario = idUsuario;
    }
    
    //GETTERS
    public String getIdIncidencia() { return idIncidencia; }
    public String getAsunto() { return asunto; }
    public String getDescripcion() { return descripcion; }
    public String getIdUsuario() { return idUsuario; }
    
    //SETTERS
    public void setIdIncidencia(String idIncidencia) { this.idIncidencia = idIncidencia; }
    public void setAsunto(String asunto) { this.asunto = asunto; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setIdUsuarioUsuario(String idUsuario) { this.idUsuario = idUsuario; }
}
