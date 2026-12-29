package es.unileon.aeal.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalificacionTest {

    @Test
    void aceptaLosLimites() {
        assertEquals(0, new Calificacion(null, null, 0).getValor());
        assertEquals(10, new Calificacion(null, null, 10).getValor());
    }

    @Test
    void rechazaNotasFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> new Calificacion(null, null, -0.1));
        assertThrows(IllegalArgumentException.class, () -> new Calificacion(null, null, 10.1));
        assertThrows(IllegalArgumentException.class,
                () -> new Calificacion(null, null, Double.NaN));
    }
}
