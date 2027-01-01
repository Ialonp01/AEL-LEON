package es.unileon.aeal.vista;

import es.unileon.aeal.modelo.Usuario;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Ventana principal, que se abre al iniciar sesión. Las pantallas se irán
 * incorporando con cada caso de uso.
 */
public class VentanaPrincipal extends JFrame {

    /**
     * Crea la ventana sin mostrarla.
     *
     * @param usuario        usuario que ha iniciado sesión
     * @param alCerrarSesion qué hacer al pulsar "Cerrar sesión"
     */
    public VentanaPrincipal(Usuario usuario, Runnable alCerrarSesion) {
        super("AEAL");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 500));

        JButton botonCerrarSesion = new JButton("Cerrar sesión");
        botonCerrarSesion.addActionListener(evento -> {
            dispose();
            alCerrarSesion.run();
        });

        JPanel sesion = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        sesion.add(new JLabel(usuario.getNombreVisible()));
        sesion.add(botonCerrarSesion);

        JPanel cabecera = new JPanel(new BorderLayout());
        cabecera.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 0));
        cabecera.add(new JLabel("AEAL"), BorderLayout.WEST);
        cabecera.add(sesion, BorderLayout.EAST);
        add(cabecera, BorderLayout.NORTH);

        JLabel titulo = new JLabel(
                "Agenda de Eventos Académicos Leonesa", SwingConstants.CENTER);
        titulo.setFont(Estilos.TITULO);
        add(titulo, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }
}
