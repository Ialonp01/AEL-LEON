package es.unileon.aeal;

import es.unileon.aeal.persistencia.ConexionBD;
import es.unileon.aeal.vista.VentanaPrincipal;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada de AEAL (Agenda de Eventos Académicos Leonesa).
 */
public final class Main {

    private Main() {
    }

    /**
     * Comprueba la conexión con la base de datos y abre la interfaz gráfica.
     *
     * @param args no se utilizan
     */
    public static void main(String[] args) {
        // Swing exige crear y modificar las ventanas desde su propio hilo.
        SwingUtilities.invokeLater(Main::iniciar);
    }

    private static void iniciar() {
        try {
            ConexionBD conexionBD = new ConexionBD(Path.of(".env"));
            try (Connection conexion = conexionBD.abrir()) {
                new VentanaPrincipal().setVisible(true);
            }
        } catch (IOException e) {
            mostrarErrorYSalir(e.getMessage());
        } catch (SQLException e) {
            mostrarErrorYSalir("No se ha podido conectar con la base de datos.\n"
                    + "Comprueba que Docker está en marcha.\n\nDetalle: " + e.getMessage());
        }
    }

    private static void mostrarErrorYSalir(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "AEAL", JOptionPane.ERROR_MESSAGE);
        System.exit(1);
    }
}
