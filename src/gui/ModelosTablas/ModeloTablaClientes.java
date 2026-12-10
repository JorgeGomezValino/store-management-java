
package gui.ModelosTablas;
import aplicacion.TiposDatos.TiposUsuarios.Cliente;
import java.util.List;
import javax.swing.table.*;

public class ModeloTablaClientes extends AbstractTableModel{
    
    private List<Cliente> clientes;
  
    public ModeloTablaClientes() {
        this.clientes = new java.util.ArrayList<>();
    }
    
    public ModeloTablaClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    @Override
    public int getColumnCount () {
        return 1;
    }

    @Override
    public int getRowCount() {
        if (clientes == null)
            return 0;
        return clientes.size();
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
            case 0: resultado = clientes.get(row).getIdUsuario(); break;
        }
        return resultado;
    }

    public void setFilas(List<Cliente> administradores) {
        this.clientes = administradores;
        fireTableDataChanged();
    }

    public Cliente obtenerFila(int i) {
        if (i < 0){
            i = 0;
        }
        return this.clientes.get(i); 
    }
}