package es.unileon.aeal.modelo;

/**
 * Usuario que gestiona los eventos académicos y sus calificaciones.
 */
public class Profesor extends Usuario {

    public Profesor(int id, String nombre, String contrasenaHash) {
        super(id, nombre, contrasenaHash);
    }

    @Override
    public Rol getRol() {
        return Rol.PROFESOR;
    }

    @Override
    public boolean puedeGestionarEventosAcademicos() {
        return true;
    }
}
