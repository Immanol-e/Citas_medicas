package com.citas;

import com.citas.db.ConexionBD;
import com.citas.vista.InicioFrame;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());

                    ConexionBD.inicializarBD();

                    InicioFrame ventana = new InicioFrame();
                    ventana.setVisible(true);

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                            null,
                            "No se pudo iniciar el sistema.\n\n" +
                                    "Verifica que MySQL esté encendido en XAMPP.\n\n" +
                                    "Detalle: " + e.getMessage(),
                            "Error al iniciar",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
    }
}