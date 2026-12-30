package es.unileon.aeal.persistencia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import es.unileon.aeal.modelo.Administrador;
import es.unileon.aeal.modelo.Alumno;
import es.unileon.aeal.modelo.Profesor;
import es.unileon.aeal.modelo.Rol;
import es.unileon.aeal.modelo.Usuario;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Prueba el repositorio contra la base de datos real. Si Docker no está en
 * marcha, estas pruebas se omiten en lugar de fallar.
 */
class RepositorioUsuariosTest {

    private static final String PRUEBA = "usuario_de_prueba";

    private ConexionBD conexionBD;
    private RepositorioUsuarios repositorio;

    @BeforeEach
    void preparar() throws SQLException {
        try {
            conexionBD = new ConexionBD(Path.of(".env"));
            conexionBD.abrir().close();
        } catch (IOException | SQLException e) {
            assumeTrue(false, "Base de datos no disponible: " + e.getMessage());
        }
        repositorio = new RepositorioUsuarios(conexionBD);
        borrarUsuarioDePrueba();
    }

    @AfterEach
    void limpiar() throws SQLException {
        if (repositorio != null) {
            borrarUsuarioDePrueba();
        }
    }

    @Test
    void creaLaSubclaseQueCorrespondeAlRol() throws SQLException {
        assertInstanceOf(Administrador.class, repositorio.buscar("admin").orElseThrow());
        assertInstanceOf(Profesor.class, repositorio.buscar("marta").orElseThrow());
        assertInstanceOf(Alumno.class, repositorio.buscar("lucia").orElseThrow());
    }

    @Test
    void unNombreInexistenteNoDevuelveNada() throws SQLException {
        assertTrue(repositorio.buscar("no_existe").isEmpty());
    }

    @Test
    void laInyeccionDeSqlNoFunciona() throws SQLException {
        assertTrue(repositorio.buscar("' OR '1'='1").isEmpty());
    }

    @Test
    void guardaYCambiaElRol() throws SQLException {
        repositorio.guardar(PRUEBA, "hash", Rol.ALUMNO);
        Usuario guardado = repositorio.buscar(PRUEBA).orElseThrow();
        assertEquals(Rol.ALUMNO, guardado.getRol());

        repositorio.cambiarRol(guardado.getId(), Rol.PROFESOR);
        assertEquals(Rol.PROFESOR, repositorio.buscar(PRUEBA).orElseThrow().getRol());
    }

    @Test
    void noAdmiteNombresRepetidos() throws SQLException {
        repositorio.guardar(PRUEBA, "hash", Rol.ALUMNO);

        assertThrows(SQLException.class,
                () -> repositorio.guardar(PRUEBA, "hash", Rol.ALUMNO));
    }

    @Test
    void elUsuarioDadoDeBajaDejaDeAparecer() throws SQLException {
        repositorio.guardar(PRUEBA, "hash", Rol.ALUMNO);
        int activos = repositorio.listar().size();

        repositorio.darDeBaja(repositorio.buscar(PRUEBA).orElseThrow().getId());

        assertTrue(repositorio.buscar(PRUEBA).isEmpty());
        assertEquals(activos - 1, repositorio.listar().size());
    }

    private void borrarUsuarioDePrueba() throws SQLException {
        try (Connection conexion = conexionBD.abrir();
                PreparedStatement sentencia = conexion.prepareStatement(
                        "DELETE FROM usuario WHERE nombre = ?")) {
            sentencia.setString(1, PRUEBA);
            sentencia.executeUpdate();
        }
    }
}
