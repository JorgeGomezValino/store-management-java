/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aplicacion.TiposDatos;

import java.util.*;

/**
 *
 * @author alumnogreibd
 */
public class Carrito {
    private final Map<Producto, Integer> productos;

    public Carrito() {
        productos = new HashMap<>();
    }

    // Añadir producto al carrito
    public void anadirProducto(Producto p) {
        productos.put(p, productos.getOrDefault(p, 0) + 1);
    }

    // Vaciar carrito
    public void vaciar() {
        productos.clear();
    }

    // Devuelve el mapa de productos en el carrito
    public Map<Producto, Integer> getProductos() {
        return productos;
    }

    // Devuelve una lista de productos (sin repetir)
    public List<Producto> getListaProductos() {
        return new ArrayList<>(productos.keySet());
    }

    // Devuelve la cantidad de un producto en el carrito
    public int getCantidad(Producto p) {
        return productos.getOrDefault(p, 0);
    }
}

