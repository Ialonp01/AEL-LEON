package es.unileon.aeal.servicio;

import java.nio.charset.StandardCharsets;
import org.mindrot.jbcrypt.BCrypt;

/**
 * Cifra y comprueba contraseñas con BCrypt. El resumen no se puede deshacer:
 * para comprobar una contraseña se vuelve a cifrar y se comparan los resultados.
 */
public final class Contrasenas {

    /** Número mínimo de caracteres de una contraseña nueva. */
    public static final int LONGITUD_MINIMA = 8;

    /** BCrypt ignora lo que pase de 72 bytes, así que no se admite. */
    private static final int MAX_BYTES = 72;

    /** Coste del cifrado: cada unidad más duplica el tiempo que tarda. */
    private static final int COSTE = 12;

    private Contrasenas() {
    }

    /**
     * Cifra una contraseña nueva. Dos llamadas con la misma contraseña dan
     * resúmenes distintos, porque cada uno incluye una sal aleatoria.
     *
     * @param contrasena contraseña original
     * @return resumen BCrypt, de 60 caracteres
     * @throws IllegalArgumentException si es demasiado corta o demasiado larga
     */
    public static String cifrar(String contrasena) {
        if (contrasena == null || contrasena.length() < LONGITUD_MINIMA) {
            throw new IllegalArgumentException("La contraseña debe tener al menos "
                    + LONGITUD_MINIMA + " caracteres.");
        }
        if (contrasena.getBytes(StandardCharsets.UTF_8).length > MAX_BYTES) {
            throw new IllegalArgumentException("La contraseña es demasiado larga.");
        }
        return BCrypt.hashpw(contrasena, BCrypt.gensalt(COSTE));
    }

    /**
     * Comprueba si una contraseña corresponde a un resumen.
     *
     * @param contrasena contraseña escrita por el usuario
     * @param hash       resumen guardado en la base de datos
     * @return {@code true} si coinciden
     */
    public static boolean coincide(String contrasena, String hash) {
        return BCrypt.checkpw(contrasena, hash);
    }
}
