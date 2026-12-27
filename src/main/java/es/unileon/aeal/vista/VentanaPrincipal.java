package es.unileon.aeal.vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/**
 * Ventana principal de la aplicación. De momento solo muestra el título;
 * las pantallas se irán incorporando con cada caso de uso.
 */
public class VentanaPrincipal extends JFrame {

    /** Tipo de letra de toda la aplicación, exigido por REQ02. */
    private static final String FUENTE = "Arial";

    /** Crea la ventana sin mostrarla. */
    public VentanaPrincipal() {
        super("AEAL");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 500));

        JLabel titulo = new JLabel(
                "Agenda de Eventos Académicos Leonesa", SwingConstants.CENTER);
        titulo.setFont(new Font(FUENTE, Font.BOLD, 26));
        add(titulo, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }
}
