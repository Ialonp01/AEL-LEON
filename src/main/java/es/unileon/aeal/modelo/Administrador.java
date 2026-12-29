package es.unileon.aeal.modelo;

/**
 * Usuario con todos los permisos, incluida la gestión de otros usuarios.
 */
public class Administrador extends Usuario {

    public Administrador(int id, String nombre, String contrasenaHash) {
        super(id, nombre, contrasenaHash);
    }

    @Override
    public Rol getRol() {
        return Rol.ADMINISTRADOR;
    }

    @Override
    public boolean puedeGestionarEventosAcademicos() {
        return true;
    }

    @Override
    public boolean puedeGestionarUsuarios() {
        return true;
    }
}
