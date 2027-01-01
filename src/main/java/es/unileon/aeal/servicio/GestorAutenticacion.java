package es.unileon.aeal.servicio;

import es.unileon.aeal.modelo.Usuario;
import es.unileon.aeal.persistencia.RepositorioUsuarios;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Comprueba quién puede entrar en la aplicación y anota en un fichero los
 * intentos fallidos (RNF01).
 */
public class GestorAutenticacion {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final RepositorioUsuarios repositorio;
    private final Path ficheroFallos;

    /**
     * @param repositorio   de dónde se leen los usuarios
     * @param ficheroFallos fichero de fallos; se crea solo si hace falta
     */
    public GestorAutenticacion(RepositorioUsuarios repositorio, Path ficheroFallos) {
        this.repositorio = repositorio;
        this.ficheroFallos = ficheroFallos;
    }

    /**
     * Comprueba un nombre de usuario y su contraseña.
     *
     * @param nombre     nombre escrito por el usuario
     * @param contrasena contraseña escrita por el usuario
     * @return el usuario, o vacío si los datos no son correctos
     * @throws SQLException si falla la base de datos
     */
    public Optional<Usuario> validarCredenciales(String nombre, String contrasena)
            throws SQLException {
        Optional<Usuario> usuario;
        try {
            usuario = repositorio.buscar(nombre);
        } catch (SQLException e) {
            registrarFallo(nombre, "error de la base de datos: " + e.getMessage());
            throw e;
        }
        if (usuario.isEmpty()) {
            registrarFallo(nombre, "el usuario no existe o está dado de baja");
            return Optional.empty();
        }
        if (!Contrasenas.coincide(contrasena, usuario.get().getContrasenaHash())) {
            registrarFallo(nombre, "contraseña incorrecta");
            return Optional.empty();
        }
        return usuario;
    }

    /** Añade una línea al fichero de fallos. Nunca incluye la contraseña. */
    private void registrarFallo(String nombre, String motivo) {
        String linea = LocalDateTime.now().format(FORMATO_FECHA)
                + " | " + enUnaLinea(nombre) + " | " + enUnaLinea(motivo)
                + System.lineSeparator();
        try {
            Files.createDirectories(ficheroFallos.toAbsolutePath().getParent());
            Files.writeString(ficheroFallos, linea,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            // No poder anotar el fallo no debe impedir que se use la aplicación.
            System.err.println("No se ha podido registrar el fallo: " + e.getMessage());
        }
    }

    /** Quita los saltos de línea, para que nadie pueda falsear el fichero. */
    private static String enUnaLinea(String texto) {
        return texto.replaceAll("\\p{Cntrl}+", " ");
    }
}
