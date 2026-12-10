/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion.TiposDatos;

import java.util.Date;

/**
 *
 * @author alumnogreibd
 */
public class Resena {
    private String id;
    private int puntuacion;
    private String comentario;
    private Date fecha;
    private String idProducto;
    private String idUsuario;

    public Resena(String id, int puntuacion, String comentario, Date fecha, String idProducto, String idUsuario) {
        this.id = id;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.fecha = fecha;
        this.idProducto = idProducto;
        this.idUsuario = idUsuario;
    }

    //GETTERS
    public String getId() { return id; }
    public int getPuntuacion() { return puntuacion; }
    public String getComentario() { return comentario; }
    public Date getFecha() { return fecha; }
    public String getIdProducto() { return idProducto; }
    public String getIdUsuario() { return idUsuario; }

    //SETTERS
    public void setId(String id) { this.id = id; }
    public void setPuntuacion(int puntuacion) { this.puntuacion = puntuacion; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public void setIdProducto(String idProducto) { this.idProducto = idProducto; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }
}

