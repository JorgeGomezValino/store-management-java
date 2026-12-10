package gui.ModelosTablas;

import aplicacion.FachadaAplicacion;
import aplicacion.TiposDatos.Pedido;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaGestionPedidos extends AbstractTableModel {

    FachadaAplicacion fa;

    private List<Pedido> pedidos;

    private List<List<String>> productos;
    private List<String> idsUsuarios;

    public ModeloTablaGestionPedidos() {
        this.pedidos = new java.util.ArrayList<>();
    }

    public ModeloTablaGestionPedidos(List<Pedido> pedidos, List<List<String>> productos, List<String> idsUsuarios) {
        this.pedidos = pedidos;
        this.productos = productos;
        this.idsUsuarios = idsUsuarios;
    }

    @Override
    public int getColumnCount() {
        return 5; // Antes 3, ahora 5
    }

    @Override
    public int getRowCount() {
        if (pedidos == null) {
            return 0;
        }
        return pedidos.size();
    }

    @Override
    public String getColumnName(int col) {
        String nombre = "";

        switch (col) {
            case 0:
                nombre = "Id";
                break;
            case 1:
                nombre = "Fecha";
                break;
            case 2:
                nombre = "Fecha de entrega";
                break;
            case 3:
                nombre = "Productos";
                break;
            case 4:
                nombre = "Usuario";
                break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col) {
        Class clase = null;

        switch (col) {
            case 0:
                clase = String.class;
                break;
            case 1:
                clase = java.util.Date.class;
                break;
            case 2:
                clase = java.util.Date.class;
                break;
            case 3:
                clase = String.class;
                break; // Lista de nombres → String
            case 4:
                clase = String.class;
                break; // Nombre de usuario
        }
        return clase;
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }

    @Override
    public Object getValueAt(int row, int col) {
        Pedido pedido = pedidos.get(row);
        Object resultado = null;

        switch (col) {
            case 0:
                resultado = pedido.getIdPedido();
                break;
            case 1:
                resultado = pedido.getFechaPedido();
                break;
            case 2:
                resultado = pedido.getFechaEntrega();
                break;
            case 3:
                // Convertir la lista de productos a String separado por comas
                if (productos != null && row < productos.size()) {
                    resultado = String.join(", ", productos.get(row));
                } else {
                    resultado = ""; // Valor por defecto si no hay productos
                }
                break;
            case 4:
                if (idsUsuarios != null && row < idsUsuarios.size()) {
                    resultado = idsUsuarios.get(row);
                } else {
                    resultado = ""; // Valor por defecto si no hay usuario
                }
                break;
        }
        return resultado;
    }

    public void setFilas(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        fireTableDataChanged();
    }

    public Pedido obtenerFila(int i) {
        if (i < 0) {
            i = 0;
        }
        return this.pedidos.get(i);
    }
}

