package es.unileon.aeal.servicio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContrasenasTest {

    @Test
    void reconoceLaContrasenaCorrectaYRechazaLasDemas() {
        String hash = Contrasenas.cifrar("contraseña1");

        assertTrue(Contrasenas.coincide("contraseña1", hash));
        assertFalse(Contrasenas.coincide("Contraseña1", hash));
        assertFalse(Contrasenas.coincide("", hash));
    }

    @Test
    void laMismaContrasenaDaResumenesDistintos() {
        String hash = Contrasenas.cifrar("leon2026");

        assertEquals(60, hash.length());
        assertNotEquals(hash, Contrasenas.cifrar("leon2026"));
    }

    @Test
    void rechazaContrasenasDemasiadoCortasOLargas() {
        assertThrows(IllegalArgumentException.class, () -> Contrasenas.cifrar("leon"));
        assertThrows(IllegalArgumentException.class, () -> Contrasenas.cifrar("x".repeat(73)));
    }
}
