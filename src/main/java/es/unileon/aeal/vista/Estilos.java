package es.unileon.aeal.vista;

import java.awt.Color;
import java.awt.Font;
import java.util.Collections;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;

/**
 * Aspecto común a todas las ventanas.
 */
public final class Estilos {

    /** Tipo de letra de toda la aplicación, exigido por REQ02. */
    public static final String FUENTE = "Arial";

    public static final Font TITULO = new Font(FUENTE, Font.BOLD, 22);
    public static final Color ERROR = new Color(176, 0, 32);

    private static final int TAMANO_TEXTO = 14;

    private Estilos() {
    }

    /**
     * Aplica el aspecto del sistema operativo y pone Arial en todos los
     * componentes. Debe llamarse antes de crear la primera ventana.
     */
    public static void aplicar() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Si falla, se queda el aspecto por defecto de Java, que también sirve.
            System.err.println("Aspecto del sistema no disponible: " + e.getMessage());
        }
        for (Object clave : Collections.list(UIManager.getDefaults().keys())) {
            if (UIManager.get(clave) instanceof Font fuente) {
                UIManager.put(clave,
                        new FontUIResource(FUENTE, fuente.getStyle(), TAMANO_TEXTO));
            }
        }
    }
}
