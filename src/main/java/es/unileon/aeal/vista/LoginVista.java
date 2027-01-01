package es.unileon.aeal.vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/**
 * Pantalla de inicio de sesión. Solo muestra y recoge datos; las decisiones las
 * toma el controlador.
 */
public class LoginVista extends JFrame {

    private final JTextField campoNombre = new JTextField(22);
    private final JPasswordField campoContrasena = new JPasswordField(22);
    private final JButton botonEntrar = new JButton("Entrar");
    // El espacio reserva el hueco, para que la ventana no salte al mostrar un error.
    private final JLabel mensaje = new JLabel(" ", SwingConstants.CENTER);

    /** Crea la ventana sin mostrarla. */
    public LoginVista() {
        super("AEAL - Iniciar sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Iniciar sesión", SwingConstants.CENTER);
        titulo.setFont(Estilos.TITULO);
        mensaje.setForeground(Estilos.ERROR);

        JLabel etiquetaNombre = new JLabel("Usuario");
        etiquetaNombre.setLabelFor(campoNombre);
        JLabel etiquetaContrasena = new JLabel("Contraseña");
        etiquetaContrasena.setLabelFor(campoContrasena);

        JPanel formulario = new JPanel(new GridLayout(0, 1, 0, 6));
        formulario.add(etiquetaNombre);
        formulario.add(campoNombre);
        formulario.add(etiquetaContrasena);
        formulario.add(campoContrasena);
        formulario.add(mensaje);
        formulario.add(botonEntrar);

        JPanel contenido = new JPanel(new BorderLayout(0, 16));
        contenido.setBorder(BorderFactory.createEmptyBorder(24, 40, 28, 40));
        contenido.add(titulo, BorderLayout.NORTH);
        contenido.add(formulario, BorderLayout.CENTER);
        setContentPane(contenido);

        // Permite entrar pulsando Intro.
        getRootPane().setDefaultButton(botonEntrar);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * @param accion qué hacer al pulsar el botón o la tecla Intro
     */
    public void alPulsarEntrar(Runnable accion) {
        botonEntrar.addActionListener(evento -> accion.run());
    }

    public String getNombre() {
        return campoNombre.getText().trim();
    }

    public String getContrasena() {
        return new String(campoContrasena.getPassword());
    }

    /**
     * Muestra un aviso y vacía la contraseña para volver a escribirla.
     *
     * @param texto aviso para el usuario
     */
    public void mostrarError(String texto) {
        mensaje.setText(texto);
        campoContrasena.setText("");
        (getNombre().isEmpty() ? campoNombre : campoContrasena).requestFocusInWindow();
    }
}
