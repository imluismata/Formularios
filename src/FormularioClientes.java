// FormularioClientes.java
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FormularioClientes extends JFrame {

    private JTextField txtId, txtDescripcion, txtDireccion, txtTelefono, txtRuc;
    private JTable tabla;
    private ClienteTableModel tableModel;
    private ArrayList<Cliente> listaClientes;

    public FormularioClientes() {

        setTitle("Formulario de Clientes");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        listaClientes = new ArrayList<>();
        tableModel = new ClienteTableModel(listaClientes);

        inicializarComponentes();
    }

    private void inicializarComponentes() {

        // Panel superior (Formulario)
        JPanel panelFormulario = new JPanel(new GridLayout(3, 4, 10, 10));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        txtId = new JTextField();
        txtDescripcion = new JTextField();
        txtDireccion = new JTextField();
        txtTelefono = new JTextField();
        txtRuc = new JTextField();

        panelFormulario.add(new JLabel("ID"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Descripción"));
        panelFormulario.add(txtDescripcion);

        panelFormulario.add(new JLabel("Dirección"));
        panelFormulario.add(txtDireccion);
        panelFormulario.add(new JLabel("Teléfono"));
        panelFormulario.add(txtTelefono);

        panelFormulario.add(new JLabel("RUC"));
        panelFormulario.add(txtRuc);

        add(panelFormulario, BorderLayout.NORTH);

        // Tabla
        tabla = new JTable(tableModel);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel();

        JButton btnNuevo = new JButton("Nuevo");
        JButton btnGuardar = new JButton("Guardar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnCancelar = new JButton("Cancelar");

        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCancelar);

        add(panelBotones, BorderLayout.SOUTH);

        // Eventos

        btnNuevo.addActionListener(e -> limpiarCampos());

        btnGuardar.addActionListener(e -> guardarCliente());

        btnEliminar.addActionListener(e -> eliminarCliente());

        btnEditar.addActionListener(e -> editarCliente());

        btnCancelar.addActionListener(e -> limpiarCampos());
    }

    private void guardarCliente() {

        Cliente cliente = new Cliente(
                txtId.getText(),
                txtDescripcion.getText(),
                txtDireccion.getText(),
                txtTelefono.getText(),
                txtRuc.getText()
        );

        listaClientes.add(cliente);
        tableModel.actualizar();
        limpiarCampos();
    }

    private void eliminarCliente() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            listaClientes.remove(fila);
            tableModel.actualizar();
        }
    }

    private void editarCliente() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            Cliente c = listaClientes.get(fila);
            c.setDescripcion(txtDescripcion.getText());
            c.setDireccion(txtDireccion.getText());
            c.setTelefono(txtTelefono.getText());
            c.setRuc(txtRuc.getText());
            tableModel.actualizar();
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtDescripcion.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtRuc.setText("");
    }
}