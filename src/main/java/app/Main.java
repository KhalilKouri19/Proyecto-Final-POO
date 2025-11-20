package app;

import controlador.ControladorPrincipal;
import vista.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                ControladorPrincipal controlador = new ControladorPrincipal();
                MainFrame frame = new MainFrame(controlador);
                frame.setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error iniciando aplicación: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
