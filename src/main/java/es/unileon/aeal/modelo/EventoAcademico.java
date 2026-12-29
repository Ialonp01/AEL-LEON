package es.unileon.aeal.modelo;

import java.time.LocalDateTime;

/**
 * Evento público de una asignatura: examen, entrega, práctica... Solo lo pueden
 * crear profesores y administradores (RF02).
 */
public class EventoAcademico extends Evento {

    private final Asignatura asignatura;

    /**
     * No comprueba el permiso del creador: eso se hace al crear el evento, porque
     * un profesor puede cambiar de rol y sus eventos anteriores siguen valiendo.
     *
     * @throws IllegalArgumentException si falta la asignatura u otro dato no es
     *                                  válido
     */
    public EventoAcademico(int numero, String titulo, String descripcion,
            LocalDateTime fechaInicio, LocalDateTime fechaFin, Usuario creador,
            Asignatura asignatura) {
        super(numero, titulo, descripcion, fechaInicio, fechaFin, creador);
        if (asignatura == null) {
            throw new IllegalArgumentException("La asignatura es obligatoria.");
        }
        this.asignatura = asignatura;
    }

    /** Los eventos académicos los ve todo el mundo. */
    @Override
    public boolean esVisiblePara(Usuario usuario) {
        return true;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }
}
