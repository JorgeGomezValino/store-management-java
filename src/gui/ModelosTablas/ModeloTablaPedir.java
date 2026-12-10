/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.ModelosTablas;

import aplicacion.TiposDatos.Producto;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author alumnogreibd
 */
public class ModeloTablaPedir extends AbstractTableModel {

    private final List<Producto> productos;
    private final List<Integer> cantidades;

    public ModeloTablaPedir(Map<Producto, Integer> carrito) {
        this.productos = new ArrayList<>(carrito.keySet());
        this.cantidades = new ArrayList<>();
        for (Producto p : productos) {
            cantidades.add(carrito.get(p));
        }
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
    public String getColumnName(int column) {
        return switch (column) {
            case 0 -> "Nombre";
            case 1 -> "Precio";
            case 2 -> "Cantidad";
            default -> "";
        };
    }

    @Override
    public Object getValueAt(int row, int column) {
        Producto p = productos.get(row);
        return switch (column) {
            case 0 -> p.getNombre();
            case 1 -> p.getPrecio();
            case 2 -> cantidades.get(row);
            default -> null;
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
}

