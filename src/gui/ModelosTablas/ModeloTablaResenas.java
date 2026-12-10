
package gui.ModelosTablas;
import aplicacion.TiposDatos.Resena;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaResenas extends AbstractTableModel {
    
    private List<Resena> resenas;
  
    public ModeloTablaResenas() {
        this.resenas = new java.util.ArrayList<>();
    }
    
    public ModeloTablaResenas(List<Resena> resenas) {
        this.resenas = resenas;
    }

    @Override
    public int getColumnCount () {
        return 4;
    }

    @Override
    public int getRowCount() {
        if (resenas == null)
            return 0;
        return resenas.size();
    }

    @Override
    public String getColumnName(int col) {
        String nombre="";

        switch (col){
            case 0: nombre = "Puntuacion"; break;
            case 1: nombre = "Fecha"; break;
            case 2: nombre = "Usuario"; break;
            case 3: nombre = "Comentario"; break;
        }
        return nombre;
    }

    @Override
    public Class getColumnClass(int col) {
        Class clase=null;

        switch (col){
            case 0: clase = java.lang.Integer.class; break;
            case 1: clase = java.util.Date.class; break;
            case 2: clase = java.lang.String.class; break;
            case 3: clase = java.lang.String.class; break;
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
            case 0: resultado = resenas.get(row).getPuntuacion(); break;
            case 1: resultado = resenas.get(row).getFecha(); break;
            case 2: resultado = resenas.get(row).getIdUsuario(); break;
            case 3: resultado = resenas.get(row).getComentario(); break;
        }
        return resultado;
    }

    public void setFilas(List<Resena> resenas) {
        this.resenas = resenas;
        fireTableDataChanged();
    }

    public Resena obtenerFila(int i) {
        if (i < 0){
            i = 0;
        }
        return this.resenas.get(i); 
    }
}
