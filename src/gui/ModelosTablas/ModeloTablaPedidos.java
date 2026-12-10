
package gui.ModelosTablas;
import aplicacion.TiposDatos.Pedido;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaPedidos extends AbstractTableModel {
    
    private List<Pedido> pedidos;
  
    public ModeloTablaPedidos(){
        this.pedidos = new java.util.ArrayList<>();
    }

    @Override
    public int getColumnCount () {
        return 3;
    }

    @Override
    public int getRowCount() {
        if (pedidos == null)
            return 0;
        return pedidos.size();
    }

    @Override
    public String getColumnName(int col) {
        String nombre="";

        switch (col){
            case 0: nombre = "Id"; break;
            case 1: nombre = "Fecha"; break;
            case 2: nombre = "Fecha de entrega"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col) {
        Class clase=null;

        switch (col){
            case 0: clase = java.lang.String.class; break;
            case 1: clase = java.util.Date.class; break;
            case 2: clase = java.util.Date.class; break;
        }
        return clase;
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }

    @Override
    public Object getValueAt(int row, int col) {
        Object resultado=null;

        switch (col){
            case 0: resultado = pedidos.get(row).getIdPedido(); break;
            case 1: resultado = pedidos.get(row).getFechaPedido(); break;
            case 2: resultado = pedidos.get(row).getFechaEntrega(); break;
        }
        return resultado;
    }

    public void setFilas(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        fireTableDataChanged();
    }

    public Pedido obtenerFila(int i) {
        if (i < 0){
            i = 0;
        }
        return this.pedidos.get(i); 
    }
}
