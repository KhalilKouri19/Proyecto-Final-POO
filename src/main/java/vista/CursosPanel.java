package vista;

import controlador.ControladorPrincipal;
import modelo.Curso;
import modelo.Estudiante;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class CursosPanel extends JPanel {
    private ControladorPrincipal controlador;
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtNombre;
    private JTextField txtCodigo;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnVerEstudiantes, btnAsignar;

    public CursosPanel(ControladorPrincipal controlador) {
        this.controlador = controlador;
        setLayout(new BorderLayout(8,8));
        initComponents();
        cargarTabla();
    }

    private void initComponents() {
        tableModel = new DefaultTableModel(new Object[] {"ID","Nombre","Codigo"}, 0) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(3,2,5,5));
        txtNombre = new JTextField();
        txtCodigo = new JTextField();
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Codigo:")); form.add(txtCodigo);

        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnVerEstudiantes = new JButton("Ver Estudiantes");
        btnAsignar = new JButton("Asignar Estudiante");

        JPanel buttons = new JPanel();
        buttons.add(btnAgregar); buttons.add(btnActualizar); buttons.add(btnEliminar);
        buttons.add(btnVerEstudiantes); buttons.add(btnAsignar);

        JPanel south = new JPanel(new BorderLayout());
        south.add(form, BorderLayout.CENTER);
        south.add(buttons, BorderLayout.SOUTH);
        add(south, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> onAgregar());
        btnActualizar.addActionListener(e -> onActualizar());
        btnEliminar.addActionListener(e -> onEliminar());
        btnVerEstudiantes.addActionListener(e -> onVerEstudiantes());
        btnAsignar.addActionListener(e -> onAsignar());
    }

    private void cargarTabla() {
        try {
            tableModel.setRowCount(0);
            List<Curso> lista = controlador.listarCursos();
            for (Curso c : lista) {
                tableModel.addRow(new Object[] { c.getId(), c.getNombre(), c.getCodigo() });
            }
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    private void onAgregar() {
        try {
            String nombre = txtNombre.getText().trim();
            String codigo = txtCodigo.getText().trim();
            if (nombre.isEmpty() || codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y codigo son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            controlador.agregarCurso(new Curso(nombre, codigo));
            txtNombre.setText(""); txtCodigo.setText(""); cargarTabla();
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    private void onActualizar() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un curso", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        try {
            int id = (int) tableModel.getValueAt(row,0);
            String nombre = txtNombre.getText().trim();
            String codigo = txtCodigo.getText().trim();
            if (nombre.isEmpty() || codigo.isEmpty()) { JOptionPane.showMessageDialog(this, "Nombre y codigo son obligatorios", "Error", JOptionPane.ERROR_MESSAGE); return; }
            controlador.actualizarCurso(new Curso(id, nombre, codigo));
            cargarTabla();
        } catch (SQLException ex) { mostrarError(ex); }
    }

    private void onEliminar() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un curso", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        int id = (int) tableModel.getValueAt(row,0);
        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar curso seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            try {
                controlador.eliminarCurso(id);
                cargarTabla();
            } catch (SQLException ex) { mostrarError(ex); }
        }
    }

    private void onVerEstudiantes() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un curso", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        try {
            int id = (int) tableModel.getValueAt(row,0);
            List<Estudiante> lista = controlador.estudiantesPorCurso(id);
            StringBuilder sb = new StringBuilder();
            for (Estudiante e : lista) {
                sb.append(e.getId()).append(" - ").append(e.getNombre()).append(" - ").append(e.getDni()).append("\n");
            }
            JOptionPane.showMessageDialog(this, sb.length()==0?"No hay estudiantes inscritos":sb.toString(), "Estudiantes inscritos", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) { mostrarError(ex); }
    }

    private void onAsignar() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Seleccione un curso", "Aviso", JOptionPane.WARNING_MESSAGE); return; }
        try {
            int cursoId = (int) tableModel.getValueAt(row,0);
            String sid = JOptionPane.showInputDialog(this, "ID del estudiante a asignar:"); if (sid==null) return;
            int estudianteId = Integer.parseInt(sid.trim());
            controlador.inscribir(estudianteId, cursoId);
            JOptionPane.showMessageDialog(this, "Estudiante asignado al curso", "OK", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "ID inválido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) { mostrarError(ex); }
    }

    private void mostrarError(Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
}
