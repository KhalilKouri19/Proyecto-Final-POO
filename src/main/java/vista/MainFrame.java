package vista;

import controlador.ControladorPrincipal;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private ControladorPrincipal controlador;

    public MainFrame(ControladorPrincipal controlador) {
        super("Proyecto Final POO - Integración POO"); this.controlador = controlador; init();
    }

    private void init() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000,650);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo"); JMenuItem miSalir = new JMenuItem("Salir"); miSalir.addActionListener(e -> System.exit(0)); menuArchivo.add(miSalir);
        menuBar.add(menuArchivo); setJMenuBar(menuBar);

        JTabbedPane tabs = new JTabbedPane();
        try {
            tabs.addTab("Estudiantes", new EstudiantesPanel(controlador));
            tabs.addTab("Cursos", new CursosPanel(controlador));
        } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(this, "Error iniciando panels: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
        add(tabs, BorderLayout.CENTER);
    }
}
