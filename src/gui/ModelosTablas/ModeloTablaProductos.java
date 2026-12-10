
package gui.ModelosTablas;
import aplicacion.TiposDatos.Producto;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaProductos extends AbstractTableModel{
    
    private List<Producto> productos;
  
    public ModeloTablaProductos() {
        this.productos = new java.util.ArrayList<>();
    }
    
    public ModeloTablaProductos(List<Producto> productos) {
        this.productos = productos;
    }

    @Override
    public int getColumnCount () {
        return 4;
    }

    @Override
    public int getRowCount() {
        if (productos == null)
            return 0;
        return productos.size();
    }

    @Override
    public String getColumnName(int col) {
        String nombre="";

        switch (col){
            case 0: nombre = "Id"; break;
            case 1: nombre = "Nombre"; break;
            case 2: nombre = "Precio"; break;
            case 3: nombre = "Stock"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col) {
        Class clase=null;

        switch (col){
            case 0: clase = java.lang.String.class; break;
            case 1: clase = java.lang.String.class; break;
            case 2: clase = java.lang.Float.class; break;
            case 3: clase = java.lang.Integer.class; break;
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
            case 0: resultado = productos.get(row).getId(); break;
            case 1: resultado = productos.get(row).getNombre(); break;
            case 2: resultado = productos.get(row).getPrecio(); break;
            case 3: resultado = productos.get(row).getStock(); break;
        }
        return resultado;
    }

    public void setFilas(List<Producto> productos) {
        this.productos = productos;
        fireTableDataChanged();
    }

    public Producto obtenerFila(int i) {
        if (i < 0){
            i = 0;
        }
        return this.productos.get(i); 
    }
}
