package es.unileon.aeal.servicio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import es.unileon.aeal.modelo.Alumno;
import es.unileon.aeal.modelo.Usuario;
import es.unileon.aeal.persistencia.RepositorioUsuarios;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GestorAutenticacionTest {

    private static final Usuario LUCIA =
            new Alumno(4, "lucia", Contrasenas.cifrar("leon2026"));

    @TempDir
    Path carpeta;

    private Path fichero;
    private GestorAutenticacion gestor;

    @BeforeEach
    void preparar() {
        fichero = carpeta.resolve("logs").resolve("fallos.log");
        gestor = new GestorAutenticacion(new RepositorioFalso(), fichero);
    }

    @Test
    void entraConLosDatosCorrectosSinRegistrarNada() throws SQLException {
        assertEquals(Optional.of(LUCIA), gestor.validarCredenciales("lucia", "leon2026"));
        assertFalse(Files.exists(fichero));
    }

    @Test
    void registraLaContrasenaIncorrectaSinGuardarla() throws Exception {
        assertTrue(gestor.validarCredenciales("lucia", "secreta123").isEmpty());

        String registro = Files.readString(fichero);
        assertTrue(registro.contains("lucia | contraseña incorrecta"));
        assertFalse(registro.contains("secreta123"));
    }

    @Test
    void registraElUsuarioInexistente() throws Exception {
        assertTrue(gestor.validarCredenciales("nadie", "leon2026").isEmpty());

        assertTrue(Files.readString(fichero).contains("nadie | el usuario no existe"));
    }

    @Test
    void registraLosErroresDeLaBaseDeDatos() throws IOException {
        assertThrows(SQLException.class, () -> gestor.validarCredenciales("error", "x"));

        assertTrue(Files.readString(fichero).contains("error de la base de datos"));
    }

    @Test
    void cadaFalloOcupaUnaSolaLinea() throws Exception {
        gestor.validarCredenciales("uno\nlinea falsa", "x");
        gestor.validarCredenciales("dos", "x");

        List<String> lineas = Files.readAllLines(fichero);
        assertEquals(2, lineas.size());
    }

    /** Sustituye a la base de datos: solo conoce a lucia. */
    private static class RepositorioFalso extends RepositorioUsuarios {

        RepositorioFalso() {
            super(null);
        }

        @Override
        public Optional<Usuario> buscar(String nombre) throws SQLException {
            if (nombre.equals("error")) {
                throw new SQLException("sin conexión");
            }
            return nombre.equals("lucia") ? Optional.of(LUCIA) : Optional.empty();
        }
    }
}
