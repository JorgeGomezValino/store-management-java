/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion.TiposDatos;

/**
 *
 * @author alumnogreibd
 */
public class Producto {
    //ATRIBUTOS
    private String id;
    private Integer stock;
    private String nombre;
    private Float precio;

    //CONSTRUCTOR
    public Producto(String id, Integer stock, String nombre, Float precio) {
        this.id = id;
        this.stock = stock;
        this.nombre = nombre;
        this.precio = precio;
    }

    //GETTERS
    public String getId() { return id; }
    public Integer getStock() { return stock; }
    public String getNombre() { return nombre; }
    public Float getPrecio() { return precio; }

    //SETTERS
    public void setId(String id) { this.id = id; }
    public void setStock(Integer stock) { this.stock = stock; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(Float precio) { this.precio = precio; }
}
