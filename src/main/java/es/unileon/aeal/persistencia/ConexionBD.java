package es.unileon.aeal.persistencia;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Abre conexiones con MySQL usando los datos del fichero {@code .env}, el mismo
 * que lee Docker al crear la base de datos.
 */
public class ConexionBD {

    private final String url;
    private final String usuario;
    private final String contrasena;

    /**
     * Lee la configuración, sin conectarse todavía.
     *
     * @param fichero ruta del fichero {@code .env}
     * @throws IOException si el fichero no existe o le falta algún dato
     */
    public ConexionBD(Path fichero) throws IOException {
        if (!Files.exists(fichero)) {
            throw new IOException("No se encuentra el fichero " + fichero.toAbsolutePath()
                    + ". Copia .env.example como .env.");
        }
        Map<String, String> datos = leer(fichero);
        this.url = "jdbc:mysql://localhost:" + obtener(datos, "AEAL_BD_PUERTO")
                + "/" + obtener(datos, "AEAL_BD_NOMBRE");
        this.usuario = obtener(datos, "AEAL_BD_USUARIO");
        this.contrasena = obtener(datos, "AEAL_BD_CONTRASENA");
    }

    /**
     * Abre una conexión nueva. Quien la pide debe cerrarla, normalmente con
     * try-with-resources.
     *
     * @return conexión abierta
     * @throws SQLException si MySQL no responde o rechaza las credenciales
     */
    public Connection abrir() throws SQLException {
        return DriverManager.getConnection(url, usuario, contrasena);
    }

    /** Convierte las líneas CLAVE=valor en un mapa, ignorando los comentarios. */
    private static Map<String, String> leer(Path fichero) throws IOException {
        Map<String, String> datos = new HashMap<>();
        for (String linea : Files.readAllLines(fichero)) {
            int igual = linea.indexOf('=');
            if (igual > 0 && !linea.startsWith("#")) {
                datos.put(linea.substring(0, igual).trim(),
                        linea.substring(igual + 1).trim());
            }
        }
        return datos;
    }

    private static String obtener(Map<String, String> datos, String clave)
            throws IOException {
        String valor = datos.get(clave);
        if (valor == null || valor.isEmpty()) {
            throw new IOException("Falta " + clave + " en el fichero .env.");
        }
        return valor;
    }
}
