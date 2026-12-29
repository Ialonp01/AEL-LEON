package es.unileon.aeal.modelo;

/**
 * Perfiles de usuario. Cada uno corresponde a una fila de la tabla {@code rol}.
 */
public enum Rol {

    ADMINISTRADOR("administrador"),
    PROFESOR("profesor"),
    ALUMNO("alumno");

    private final String nombre;

    Rol(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return nombre del rol tal como está guardado en la base de datos
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Busca el rol que corresponde a un nombre de la base de datos.
     *
     * @param nombre nombre guardado en la tabla {@code rol}
     * @return el rol correspondiente
     * @throws IllegalArgumentException si no existe ningún rol con ese nombre
     */
    public static Rol desdeNombre(String nombre) {
        for (Rol rol : values()) {
            if (rol.nombre.equals(nombre)) {
                return rol;
            }
        }
        throw new IllegalArgumentException("Rol desconocido: " + nombre);
    }
}
