/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.ModelosTablas;

import aplicacion.TiposDatos.Producto;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
/**
 *
 * @author alumnogreibd
 */
public class ModeloTablaProductosCarrito extends AbstractTableModel {

    private final List<Producto> productos;
    private final Map<Producto, Integer> carrito;

    public ModeloTablaProductosCarrito(Map<Producto, Integer> carrito) {
        this.carrito = carrito;
        this.productos = new ArrayList<>(carrito.keySet());
    }

    @Override
    public int getRowCount() {
        return productos.size();
    }

    @Override
    public int getColumnCount() {
        return 3; // Nombre, Precio, Cantidad
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Producto producto = productos.get(rowIndex);
        switch (columnIndex) {
            case 0: return producto.getNombre();
            case 1: return producto.getPrecio();
            case 2: return carrito.get(producto);
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return switch (column) {
            case 0 -> "Nombre";
            case 1 -> "Precio";
            case 2 -> "Cantidad";
            default -> "";
        };
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0 -> String.class;
            case 1 -> Double.class;
            case 2 -> Integer.class;
            default -> Object.class;
        };
    }

    public Producto obtenerFila(int fila) {
        return productos.get(fila);
    }

    public void actualizarDatos() {
        productos.clear();
        productos.addAll(carrito.keySet());
        fireTableDataChanged();
    }
}
