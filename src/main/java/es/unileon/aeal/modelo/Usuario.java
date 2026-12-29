package es.unileon.aeal.modelo;

/**
 * Persona que puede entrar en la aplicación. Cada subclase indica su rol y
 * redefine los permisos que tiene.
 */
public abstract class Usuario {

    private final int id;
    private final String nombre;
    private final String contrasenaHash;

    /**
     * @param id             identificador en la base de datos
     * @param nombre         nombre con el que inicia sesión
     * @param contrasenaHash resumen BCrypt de la contraseña, nunca la original
     */
    protected Usuario(int id, String nombre, String contrasenaHash) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario es obligatorio.");
        }
        this.id = id;
        this.nombre = nombre;
        this.contrasenaHash = contrasenaHash;
    }

    /**
     * @return rol del usuario
     */
    public abstract Rol getRol();

    /**
     * Indica si puede crear, modificar, eliminar y calificar eventos académicos.
     *
     * @return {@code false} salvo que la subclase lo redefina
     */
    public boolean puedeGestionarEventosAcademicos() {
        return false;
    }

    /**
     * Indica si puede dar de alta o de baja usuarios y cambiar su rol (RF03).
     *
     * @return {@code false} salvo que la subclase lo redefina
     */
    public boolean puedeGestionarUsuarios() {
        return false;
    }

    /**
     * Nombre que ven los demás usuarios, con el formato nombre_rol (RF05).
     *
     * @return por ejemplo, {@code marta_profesor}
     */
    public String getNombreVisible() {
        return nombre + "_" + getRol().getNombre();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }
}
