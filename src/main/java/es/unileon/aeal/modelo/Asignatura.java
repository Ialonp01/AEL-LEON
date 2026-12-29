package es.unileon.aeal.modelo;

/**
 * Asignatura a la que pertenece un evento académico.
 */
public class Asignatura {

    private final int id;
    private final String nombre;

    public Asignatura(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * @return el nombre, que es lo que muestran las listas desplegables
     */
    @Override
    public String toString() {
        return nombre;
    }
}
