package es.unileon.aeal.modelo;

import java.time.LocalDateTime;

/**
 * Evento de la agenda. Comprueba sus propios datos al crearse, de modo que no
 * puede existir un evento sin título o que termine antes de empezar.
 */
public abstract class Evento {

    /** Longitud máxima del título, igual que en la tabla {@code evento}. */
    public static final int MAX_TITULO = 100;

    /** Longitud máxima de la descripción, igual que en la tabla {@code evento}. */
    public static final int MAX_DESCRIPCION = 500;

    private final int numero;
    private final String titulo;
    private final String descripcion;
    private final LocalDateTime fechaInicio;
    private final LocalDateTime fechaFin;
    private final Usuario creador;

    /**
     * @param numero      número único; 0 si todavía no se ha guardado
     * @param titulo      título, obligatorio
     * @param descripcion texto libre, puede estar vacío
     * @param fechaInicio comienzo del evento
     * @param fechaFin    final del evento, nunca anterior al comienzo
     * @param creador     usuario que lo crea
     * @throws IllegalArgumentException si algún dato no es válido; el mensaje
     *                                  está pensado para mostrarse al usuario
     */
    protected Evento(int numero, String titulo, String descripcion,
            LocalDateTime fechaInicio, LocalDateTime fechaFin, Usuario creador) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio.");
        }
        if (titulo.length() > MAX_TITULO) {
            throw new IllegalArgumentException(
                    "El título no puede superar los " + MAX_TITULO + " caracteres.");
        }
        if (descripcion != null && descripcion.length() > MAX_DESCRIPCION) {
            throw new IllegalArgumentException("La descripción no puede superar los "
                    + MAX_DESCRIPCION + " caracteres.");
        }
        if (fechaInicio == null || fechaFin == null) {
            throw new IllegalArgumentException("Las fechas son obligatorias.");
        }
        if (fechaFin.isBefore(fechaInicio)) {
            throw new IllegalArgumentException(
                    "El evento no puede terminar antes de empezar.");
        }
        if (creador == null) {
            throw new IllegalArgumentException("El evento debe tener un creador.");
        }
        this.numero = numero;
        this.titulo = titulo;
        this.descripcion = descripcion == null ? "" : descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.creador = creador;
    }

    /**
     * Indica si un usuario puede ver este evento en su agenda.
     *
     * @param usuario usuario que consulta
     * @return {@code true} si puede verlo
     */
    public abstract boolean esVisiblePara(Usuario usuario);

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public Usuario getCreador() {
        return creador;
    }
}
