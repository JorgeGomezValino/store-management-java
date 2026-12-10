/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion.TiposDatos;

/**
 *
 * @author alumnogreibd
 */
public class Proveedor {
    //ATRIBUTOS
    private String nombre_empresa;

    //CONSTRUCTOR
    public Proveedor(String nombre) {
        this.nombre_empresa = nombre;
    }

    //GETTERS
    public String getNombre() { return nombre_empresa; }
    
    //SETTERS
    public void setNombre(String nombre) { this.nombre_empresa = nombre; }
}
