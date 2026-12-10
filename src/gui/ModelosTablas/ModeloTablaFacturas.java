package gui.ModelosTablas;

import aplicacion.TiposDatos.Factura;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModeloTablaFacturas extends AbstractTableModel {

    private List<Factura> facturas;

    public ModeloTablaFacturas() {
        this.facturas = new java.util.ArrayList<>();
    }

    public ModeloTablaFacturas(List<Factura> facturas) {
        this.facturas = facturas;
    }

    @Override
    public int getRowCount() {
        return facturas == null ? 0 : facturas.size();
    }

    @Override
    public int getColumnCount() {
        return 3;
    }

    @Override
    public String getColumnName(int col) {
        return switch (col) {
            case 0 -> "ID pedido";
            case 1 -> "Fecha";
            case 2 -> "Importe";
            default -> "";
        };
    }

    @Override
    public Class<?> getColumnClass(int col) {
        return switch (col) {
            case 0 -> String.class;
            case 1 -> java.util.Date.class;
            case 2 -> java.math.BigDecimal.class;
            default -> Object.class;
        };
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }

    @Override
    public Object getValueAt(int row, int col) {
        Factura factura = facturas.get(row);
        return switch (col) {
            case 0 -> factura.getIdPedido();
            case 1 -> factura.getFecha();
            case 2 -> factura.getImporte();
            default -> null;
        };
    }

    public void setFilas(List<Factura> facturas) {
        this.facturas = facturas;
        fireTableDataChanged();
    }

    public Factura obtenerFila(int fila) {
        return facturas.get(fila);
    }
}
