package es.unileon.aeal.modelo;

import java.time.LocalDateTime;

/**
 * Evento personal y privado de un usuario.
 */
public class EventoExtracurricular extends Evento {

    public EventoExtracurricular(int numero, String titulo, String descripcion,
            LocalDateTime fechaInicio, LocalDateTime fechaFin, Usuario creador) {
        super(numero, titulo, descripcion, fechaInicio, fechaFin, creador);
    }

    /** Solo lo ve quien lo ha creado, ni siquiera el administrador (RF06). */
    @Override
    public boolean esVisiblePara(Usuario usuario) {
        return getCreador().getId() == usuario.getId();
    }
}
