package es.unileon.aeal.modelo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class EventoTest {

    private static final LocalDateTime INICIO = LocalDateTime.of(2027, 1, 18, 9, 0);
    private static final LocalDateTime FIN = LocalDateTime.of(2027, 1, 18, 12, 0);

    private final Usuario admin = new Administrador(1, "admin", "");
    private final Usuario marta = new Profesor(2, "marta", "");
    private final Usuario lucia = new Alumno(4, "lucia", "");
    private final Asignatura asignatura = new Asignatura(1, "Bases de Datos");

    @Test
    void elEventoAcademicoLoVenTodos() {
        Evento examen = new EventoAcademico(1, "Examen", "", INICIO, FIN, marta, asignatura);

        assertTrue(examen.esVisiblePara(marta));
        assertTrue(examen.esVisiblePara(lucia));
    }

    @Test
    void elEventoExtracurricularSoloLoVeSuCreador() {
        Evento partido = new EventoExtracurricular(2, "Partido", "", INICIO, FIN, lucia);

        assertTrue(partido.esVisiblePara(lucia));
        assertFalse(partido.esVisiblePara(marta));
        assertFalse(partido.esVisiblePara(admin));
    }

    @Test
    void noPuedeTerminarAntesDeEmpezar() {
        assertThrows(IllegalArgumentException.class,
                () -> new EventoExtracurricular(0, "Partido", "", FIN, INICIO, lucia));
    }

    @Test
    void elTituloEsObligatorioYTieneLongitudMaxima() {
        String demasiadoLargo = "x".repeat(Evento.MAX_TITULO + 1);

        assertThrows(IllegalArgumentException.class,
                () -> new EventoExtracurricular(0, "  ", "", INICIO, FIN, lucia));
        assertThrows(IllegalArgumentException.class,
                () -> new EventoExtracurricular(0, demasiadoLargo, "", INICIO, FIN, lucia));
    }

    @Test
    void elEventoAcademicoNecesitaAsignatura() {
        assertThrows(IllegalArgumentException.class,
                () -> new EventoAcademico(0, "Examen", "", INICIO, FIN, marta, null));
    }
}
