package vista;

import controlador.ControladorPrincipal;
import modelo.Estudiante;
import util.POOExplainer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.sql.SQLException;
import java.util.List;

public class EstudiantesPanel extends JPanel {
    private ControladorPrincipal controlador;
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtNombre;
    private JTextField txtDni;
    private JTextField txtEmail;
    private JTextField txtBuscar;
    private JComboBox<String> cbOrdenar;

    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnExportar;

    public EstudiantesPanel(ControladorPrincipal controlador) {
        this.controlador = controlador;
        setLayout(new BorderLayout(8,8));
        initComponents();
        cargarTabla("", "nombre");
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[] {"ID","Nombre","DNI","Email","Tipo"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(4,2,5,5));
        txtNombre = new JTextField();
        txtDni = new JTextField();
        txtEmail = new JTextField();

        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        form.add(new JLabel("DNI:"));
        form.add(txtDni);
        form.add(new JLabel("Email:"));
        form.add(txtEmail);

        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnExportar = new JButton("Exportar CSV");

        JPanel buttons = new JPanel();
        buttons.add(btnAgregar);
        buttons.add(btnActualizar);
        buttons.add(btnEliminar);
        buttons.add(btnExportar);

        JPanel south = new JPanel(new BorderLayout());
        south.add(form, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);

        add(south, BorderLayout.SOUTH);

        // Top: search and sort
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscar = new JTextField(20);
        cbOrdenar = new JComboBox<>(new String[] {"nombre","dni","id"});
        top.add(new JLabel("Buscar:")); top.add(txtBuscar);
        top.add(new JLabel("Ordenar por:")); top.add(cbOrdenar);
        add(top, BorderLayout.NORTH);

        btnAgregar.addActionListener(e -> onAgregar());
        btnActualizar.addActionListener(e -> onActualizar());
        btnEliminar.addActionListener(e -> onEliminar());
        btnExportar.addActionListener(e -> onExportar());

        txtBuscar.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                cargarTabla(txtBuscar.getText().trim(), cbOrdenar.getSelectedItem().toString());
            }
        });
        cbOrdenar.addActionListener(e -> cargarTabla(txtBuscar.getText().trim(), cbOrdenar.getSelectedItem().toString()));

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        txtNombre.setText(tableModel.getValueAt(row,1).toString());
                        txtDni.setText(tableModel.getValueAt(row,2).toString());
                        txtEmail.setText(tableModel.getValueAt(row,3)==null?"":tableModel.getValueAt(row,3).toString());
                        // demonstrate polymorphism description
                        String tipo = tableModel.getValueAt(row,4).toString();
                        JOptionPane.showMessageDialog(EstudiantesPanel.this, "Polimorfismo: getTipo() -> " + tipo);
                    }
                }
            }
        });
    }

    private void cargarTabla(String filtro, String ordenarPor) {
        try {
            tableModel.setRowCount(0);
            List<Estudiante> lista = controlador.listarEstudiantesFiltro(filtro, ordenarPor);
            for (Estudiante e : lista) {
                tableModel.addRow(new Object[] { e.getId(), e.getNombre(), e.getDni(), e.getEmail(), POOExplainer.descripcionTipo(e) });
            }
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    private void onAgregar() {
        try {
            String nombre = txtNombre.getText().trim();
            String dni = txtDni.getText().trim();
            String email = txtEmail.getText().trim();
            if (nombre.isEmpty() || dni.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y DNI son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            controlador.agregarEstudiante(new Estudiante(nombre, dni, email));
            limpiarFormulario();
            cargarTabla(txtBuscar.getText().trim(), cbOrdenar.getSelectedItem().toString());
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    private void onActualizar() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla para actualizar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int id = (int) tableModel.getValueAt(row,0);
            String nombre = txtNombre.getText().trim();
            String dni = txtDni.getText().trim();
            String email = txtEmail.getText().trim();
            if (nombre.isEmpty() || dni.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y DNI son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            controlador.actualizarEstudiante(new Estudiante(id, nombre, dni, email));
            limpiarFormulario();
            cargarTabla(txtBuscar.getText().trim(), cbOrdenar.getSelectedItem().toString());
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    private void onEliminar() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla para eliminar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row,0);
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar estudiante seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            try {
                controlador.eliminarEstudiante(id);
                cargarTabla(txtBuscar.getText().trim(), cbOrdenar.getSelectedItem().toString());
            } catch (SQLException ex) {
                mostrarError(ex);
            }
        }
    }

    private void onExportar() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("estudiantes_export.csv"))) {
            // header
            bw.write("id,nombre,dni,email");
            bw.newLine();
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                bw.write(tableModel.getValueAt(i,0) + "," + tableModel.getValueAt(i,1) + "," + tableModel.getValueAt(i,2) + "," + (tableModel.getValueAt(i,3)==null?"":tableModel.getValueAt(i,3)));
                bw.newLine();
            }
            JOptionPane.showMessageDialog(this, "Exportado a estudiantes_export.csv", "Exportar", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText(""); txtDni.setText(""); txtEmail.setText(""); 
    }

    private void mostrarError(Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
