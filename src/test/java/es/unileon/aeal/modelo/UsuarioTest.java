package es.unileon.aeal.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UsuarioTest {

    private final Usuario admin = new Administrador(1, "admin", "");
    private final Usuario marta = new Profesor(2, "marta", "");
    private final Usuario lucia = new Alumno(4, "lucia", "");

    @Test
    void elNombreVisibleIncluyeElRol() {
        assertEquals("marta_profesor", marta.getNombreVisible());
        assertEquals("lucia_alumno", lucia.getNombreVisible());
    }

    @Test
    void soloProfesoresYAdministradoresGestionanEventosAcademicos() {
        assertTrue(admin.puedeGestionarEventosAcademicos());
        assertTrue(marta.puedeGestionarEventosAcademicos());
        assertFalse(lucia.puedeGestionarEventosAcademicos());
    }

    @Test
    void soloElAdministradorGestionaUsuarios() {
        assertTrue(admin.puedeGestionarUsuarios());
        assertFalse(marta.puedeGestionarUsuarios());
        assertFalse(lucia.puedeGestionarUsuarios());
    }
}
