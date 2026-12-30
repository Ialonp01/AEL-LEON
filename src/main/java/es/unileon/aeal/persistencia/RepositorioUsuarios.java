package es.unileon.aeal.persistencia;

import es.unileon.aeal.modelo.Administrador;
import es.unileon.aeal.modelo.Alumno;
import es.unileon.aeal.modelo.Profesor;
import es.unileon.aeal.modelo.Rol;
import es.unileon.aeal.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Lee y guarda usuarios en la base de datos. Los usuarios dados de baja no
 * aparecen en ninguna consulta.
 *
 * <p>Los datos se pasan siempre como parámetros ({@code ?}) y nunca pegados al
 * texto de la consulta, para impedir la inyección de SQL.</p>
 */
public class RepositorioUsuarios {

    private static final String CONSULTA_ACTIVOS =
            "SELECT u.id, u.nombre, u.contrasena_hash, r.nombre AS rol "
            + "FROM usuario u JOIN rol r ON r.id = u.rol_id "
            + "WHERE u.activo = TRUE ";

    private final ConexionBD conexionBD;

    public RepositorioUsuarios(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    /**
     * Busca un usuario activo por su nombre.
     *
     * @param nombre nombre con el que inicia sesión
     * @return el usuario, o vacío si no existe o está dado de baja
     * @throws SQLException si falla la base de datos
     */
    public Optional<Usuario> buscar(String nombre) throws SQLException {
        try (Connection conexion = conexionBD.abrir();
                PreparedStatement sentencia = conexion.prepareStatement(
                        CONSULTA_ACTIVOS + "AND u.nombre = ?")) {
            sentencia.setString(1, nombre);
            try (ResultSet fila = sentencia.executeQuery()) {
                return fila.next() ? Optional.of(crearUsuario(fila)) : Optional.empty();
            }
        }
    }

    /**
     * @return todos los usuarios activos, ordenados por nombre
     * @throws SQLException si falla la base de datos
     */
    public List<Usuario> listar() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        try (Connection conexion = conexionBD.abrir();
                PreparedStatement sentencia = conexion.prepareStatement(
                        CONSULTA_ACTIVOS + "ORDER BY u.nombre");
                ResultSet fila = sentencia.executeQuery()) {
            while (fila.next()) {
                usuarios.add(crearUsuario(fila));
            }
        }
        return usuarios;
    }

    /**
     * Da de alta un usuario.
     *
     * @param nombre         nombre, que no puede estar repetido
     * @param contrasenaHash contraseña ya cifrada
     * @param rol            rol inicial
     * @throws SQLException si el nombre ya existe o falla la base de datos
     */
    public void guardar(String nombre, String contrasenaHash, Rol rol) throws SQLException {
        try (Connection conexion = conexionBD.abrir();
                PreparedStatement sentencia = conexion.prepareStatement(
                        "INSERT INTO usuario (nombre, contrasena_hash, rol_id) "
                        + "VALUES (?, ?, (SELECT id FROM rol WHERE nombre = ?))")) {
            sentencia.setString(1, nombre);
            sentencia.setString(2, contrasenaHash);
            sentencia.setString(3, rol.getNombre());
            sentencia.executeUpdate();
        }
    }

    /**
     * Cambia el rol de un usuario.
     *
     * @throws SQLException si falla la base de datos
     */
    public void cambiarRol(int id, Rol rol) throws SQLException {
        try (Connection conexion = conexionBD.abrir();
                PreparedStatement sentencia = conexion.prepareStatement(
                        "UPDATE usuario SET rol_id = (SELECT id FROM rol WHERE nombre = ?) "
                        + "WHERE id = ?")) {
            sentencia.setString(1, rol.getNombre());
            sentencia.setInt(2, id);
            sentencia.executeUpdate();
        }
    }

    /**
     * Da de baja un usuario. Es un borrado lógico: la fila se conserva para no
     * perder sus eventos ni sus calificaciones.
     *
     * @throws SQLException si falla la base de datos
     */
    public void darDeBaja(int id) throws SQLException {
        try (Connection conexion = conexionBD.abrir();
                PreparedStatement sentencia = conexion.prepareStatement(
                        "UPDATE usuario SET activo = FALSE WHERE id = ?")) {
            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        }
    }

    /** Crea el objeto de la subclase que corresponde al rol de la fila. */
    private static Usuario crearUsuario(ResultSet fila) throws SQLException {
        int id = fila.getInt("id");
        String nombre = fila.getString("nombre");
        String hash = fila.getString("contrasena_hash");
        return switch (Rol.desdeNombre(fila.getString("rol"))) {
            case ADMINISTRADOR -> new Administrador(id, nombre, hash);
            case PROFESOR -> new Profesor(id, nombre, hash);
            case ALUMNO -> new Alumno(id, nombre, hash);
        };
    }
}
