package es.unileon.aeal;

import es.unileon.aeal.controlador.LoginControlador;
import es.unileon.aeal.modelo.Usuario;
import es.unileon.aeal.persistencia.ConexionBD;
import es.unileon.aeal.persistencia.RepositorioUsuarios;
import es.unileon.aeal.servicio.GestorAutenticacion;
import es.unileon.aeal.vista.Estilos;
import es.unileon.aeal.vista.LoginVista;
import es.unileon.aeal.vista.VentanaPrincipal;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada de AEAL (Agenda de Eventos Académicos Leonesa). Crea los
 * objetos de cada capa, los une y pasa de una ventana a otra.
 */
public final class Main {

    private static final Path FICHERO_CONFIGURACION = Path.of(".env");
    private static final Path FICHERO_FALLOS = Path.of("logs", "fallos_inicio_sesion.log");

    private final GestorAutenticacion gestorAutenticacion;

    private Main(ConexionBD conexionBD) {
        this.gestorAutenticacion = new GestorAutenticacion(
                new RepositorioUsuarios(conexionBD), FICHERO_FALLOS);
    }

    /**
     * Comprueba la conexión con la base de datos y abre el inicio de sesión.
     *
     * @param args no se utilizan
     */
    public static void main(String[] args) {
        // Swing exige crear y modificar las ventanas desde su propio hilo.
        SwingUtilities.invokeLater(Main::iniciar);
    }

    private static void iniciar() {
        Estilos.aplicar();
        try {
            ConexionBD conexionBD = new ConexionBD(FICHERO_CONFIGURACION);
            conexionBD.abrir().close();
            new Main(conexionBD).abrirLogin();
        } catch (IOException e) {
            mostrarErrorYSalir(e.getMessage());
        } catch (SQLException e) {
            mostrarErrorYSalir("No se ha podido conectar con la base de datos.\n"
                    + "Comprueba que Docker está en marcha.\n\nDetalle: " + e.getMessage());
        }
    }

    private void abrirLogin() {
        LoginVista vista = new LoginVista();
        new LoginControlador(vista, gestorAutenticacion, this::abrirVentanaPrincipal);
        vista.setVisible(true);
    }

    private void abrirVentanaPrincipal(Usuario usuario) {
        new VentanaPrincipal(usuario, this::abrirLogin).setVisible(true);
    }

    private static void mostrarErrorYSalir(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "AEAL", JOptionPane.ERROR_MESSAGE);
        System.exit(1);
    }
}
