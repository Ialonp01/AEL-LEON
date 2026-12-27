package es.unileon.aeal;

import es.unileon.aeal.vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada de AEAL (Agenda de Eventos Académicos Leonesa).
 */
public final class Main {

    private Main() {
    }

    /**
     * Arranca la interfaz gráfica.
     *
     * @param args no se utilizan
     */
    public static void main(String[] args) {
        // Swing exige crear y modificar las ventanas desde su propio hilo.
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
