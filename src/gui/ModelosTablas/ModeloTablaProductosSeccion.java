
package gui.ModelosTablas;
import aplicacion.TiposDatos.Producto;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaProductosSeccion extends AbstractTableModel{
    
    private List<Producto> productos;
  
    public ModeloTablaProductosSeccion() {
        this.productos = new java.util.ArrayList<>();
    }
    
    public ModeloTablaProductosSeccion(List<Producto> productos) {
        this.productos = productos;
    }

    @Override
    public int getColumnCount () {
        return 1;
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
            case 0: nombre = "Nombre"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col) {
        Class clase=null;

        switch (col){
            case 0: clase = java.lang.String.class; break;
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
            case 0: resultado = productos.get(row).getNombre(); break;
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