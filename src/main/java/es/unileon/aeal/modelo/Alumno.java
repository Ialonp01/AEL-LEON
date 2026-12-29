package es.unileon.aeal.modelo;

/**
 * Usuario que consulta la agenda y sus calificaciones. No tiene permisos
 * adicionales.
 */
public class Alumno extends Usuario {

    public Alumno(int id, String nombre, String contrasenaHash) {
        super(id, nombre, contrasenaHash);
    }

    @Override
    public Rol getRol() {
        return Rol.ALUMNO;
    }
}
