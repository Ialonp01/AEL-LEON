package es.unileon.aeal.controlador;

import es.unileon.aeal.modelo.Usuario;
import es.unileon.aeal.servicio.GestorAutenticacion;
import es.unileon.aeal.vista.LoginVista;
import java.sql.SQLException;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Controla la pantalla de inicio de sesión (UC1).
 */
public class LoginControlador {

    private final LoginVista vista;
    private final GestorAutenticacion gestor;
    private final Consumer<Usuario> alIniciarSesion;

    /**
     * @param vista           pantalla de inicio de sesión
     * @param gestor          comprueba las credenciales
     * @param alIniciarSesion qué hacer cuando un usuario entra
     */
    public LoginControlador(LoginVista vista, GestorAutenticacion gestor,
            Consumer<Usuario> alIniciarSesion) {
        this.vista = vista;
        this.gestor = gestor;
        this.alIniciarSesion = alIniciarSesion;
        vista.alPulsarEntrar(this::iniciarSesion);
    }

    private void iniciarSesion() {
        String nombre = vista.getNombre();
        String contrasena = vista.getContrasena();
        if (nombre.isEmpty() || contrasena.isEmpty()) {
            vista.mostrarError("Escribe tu usuario y tu contraseña.");
            return;
        }
        try {
            Optional<Usuario> usuario = gestor.validarCredenciales(nombre, contrasena);
            if (usuario.isPresent()) {
                vista.dispose();
                alIniciarSesion.accept(usuario.get());
            } else {
                // No se dice cuál de los dos falla, para no revelar qué usuarios existen.
                vista.mostrarError("Usuario o contraseña incorrectos.");
            }
        } catch (SQLException e) {
            vista.mostrarError("No se ha podido conectar con la base de datos.");
        }
    }
}
