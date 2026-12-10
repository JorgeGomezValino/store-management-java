
package gui.ModelosTablas;
import aplicacion.TiposDatos.TiposUsuarios.Administrador;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaAdministradores extends AbstractTableModel{
    
    private List<Administrador> administradores;
  
    public ModeloTablaAdministradores() {
        this.administradores = new java.util.ArrayList<>();
    }
    
    public ModeloTablaAdministradores(List<Administrador> administradores) {
        this.administradores = administradores;
    }

    @Override
    public int getColumnCount () {
        return 1;
    }

    @Override
    public int getRowCount() {
        if (administradores == null)
            return 0;
        return administradores.size();
    }

    @Override
    public String getColumnName(int col) {
        String nombre = "";

        switch (col) {
            case 0: nombre = "Id"; break;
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
        Object resultado = null;

        switch (col) {
            case 0: resultado = administradores.get(row).getIdUsuario(); break;
        }
        return resultado;
    }

    public void setFilas(List<Administrador> administradores) {
        this.administradores = administradores;
        fireTableDataChanged();
    }

    public Administrador obtenerFila(int i) {
        if (i < 0){
            i = 0;
        }
        return this.administradores.get(i); 
    }
}