// ClienteTableModel.java
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class ClienteTableModel extends AbstractTableModel {

    private final String[] columnas = {"ID", "Descripción", "Dirección", "Teléfono", "RUC"};
    private ArrayList<Cliente> clientes;

    public ClienteTableModel(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    @Override
    public int getRowCount() {
        return clientes.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Cliente c = clientes.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> c.getId();
            case 1 -> c.getDescripcion();
            case 2 -> c.getDireccion();
            case 3 -> c.getTelefono();
            case 4 -> c.getRuc();
            default -> null;
        };
    }

    public void actualizar() {
        fireTableDataChanged();
    }
}