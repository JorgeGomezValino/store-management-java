
package gui.ModelosTablas;
import aplicacion.TiposDatos.Seccion;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaSecciones extends AbstractTableModel{
    
    private List<Seccion> secciones;
  
    public ModeloTablaSecciones() {
        this.secciones = new java.util.ArrayList<>();
    }
    
    public ModeloTablaSecciones(List<Seccion> secciones) {
        this.secciones = secciones;
    }

    @Override
    public int getColumnCount (){
        return 1;
    }

    @Override
    public int getRowCount() {
        if (secciones == null)
            return 0;
        return secciones.size();
    }

    @Override
    public String getColumnName(int col) {
        String nombre="";

        switch (col){
            case 0: nombre = "Seccion"; break;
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
            case 0: resultado = secciones.get(row).getNombre(); break;
        }
        return resultado;
    }

    public void setFilas(List<Seccion> secciones) {
        this.secciones = secciones;
        fireTableDataChanged();
    }

    public Seccion obtenerFila(int i) {
        if (i < 0){
            i = 0;
        }
        return this.secciones.get(i); 
    }
}
