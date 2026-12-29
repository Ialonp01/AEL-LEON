package es.unileon.aeal.modelo;

/**
 * Nota de un alumno en un evento académico.
 */
public class Calificacion {

    public static final double MINIMA = 0;
    public static final double MAXIMA = 10;

    private final EventoAcademico evento;
    private final Alumno alumno;
    private final double valor;

    /**
     * @throws IllegalArgumentException si la nota no está entre 0 y 10
     */
    public Calificacion(EventoAcademico evento, Alumno alumno, double valor) {
        // Escrito en positivo para que también rechace el valor especial NaN.
        boolean valida = valor >= MINIMA && valor <= MAXIMA;
        if (!valida) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10.");
        }
        this.evento = evento;
        this.alumno = alumno;
        this.valor = valor;
    }

    public EventoAcademico getEvento() {
        return evento;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public double getValor() {
        return valor;
    }
}
