package ui;

import data.GestorEntidades;
import model.GuiaTuristico;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Ventana principal de la agencia Llanquihue Tour (interfaz gráfica básica).
 * Permite ingresar entidades mediante formularios y mostrar por pantalla el
 * resumen de las entidades registradas, usando el método mostrarResumen()
 * implementado desde la interfaz Registrable.
 * Los datos no se guardan en archivos: viven solo mientras la ventana está abierta.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public class VentanaPrincipal extends JFrame {
    private final GestorEntidades gestor = new GestorEntidades();
    private final JTextArea areaResultados = new JTextArea();

    // Campos del formulario de guía turístico
    private final JTextField txtGuiaNombre = new JTextField();
    private final JTextField txtGuiaRut = new JTextField();
    private final JTextField txtGuiaIdiomas = new JTextField();

    /**
     * Arma la ventana: pestañas de ingreso arriba, resultados al centro
     * y botones de acción abajo.
     */
    public VentanaPrincipal() {
        super("Llanquihue Tour - Gestión de entidades");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Guía turístico", crearPanelGuia());
        add(pestanas, BorderLayout.NORTH);

        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        add(crearPanelBotones(), BorderLayout.SOUTH);
    }

    /** Crea el formulario de ingreso de un guía turístico. */
    private JPanel crearPanelGuia() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Nombre:"));
        panel.add(txtGuiaNombre);
        panel.add(new JLabel("RUT:"));
        panel.add(txtGuiaRut);
        panel.add(new JLabel("Idiomas:"));
        panel.add(txtGuiaIdiomas);

        JButton btnAgregar = new JButton("Agregar guía");
        btnAgregar.addActionListener(e -> agregarGuia());
        panel.add(new JLabel(""));
        panel.add(btnAgregar);
        return panel;
    }

    /** Crea los botones de acción que se ven siempre, bajo el área de resultados. */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();

        JButton btnPrueba = new JButton("Cargar datos de prueba");
        JButton btnResumen = new JButton("Mostrar resumen");
        JButton btnEstadisticas = new JButton("Estadísticas");

        btnPrueba.addActionListener(e -> {
            gestor.cargarEntidadesDePrueba();
            mostrarResumen();
        });
        btnResumen.addActionListener(e -> mostrarResumen());
        btnEstadisticas.addActionListener(e -> areaResultados.setText(gestor.generarEstadisticas()));

        panel.add(btnPrueba);
        panel.add(btnResumen);
        panel.add(btnEstadisticas);
        return panel;
    }

    /**
     * Crea un guía con los datos del formulario y lo agrega al gestor.
     * Si algún dato es inválido, muestra el mensaje de error del Validador.
     */
    private void agregarGuia() {
        try {
            GuiaTuristico guia = new GuiaTuristico(
                    txtGuiaNombre.getText().trim(),
                    txtGuiaRut.getText().trim(),
                    txtGuiaIdiomas.getText().trim());
            gestor.agregarEntidad(guia);

            txtGuiaNombre.setText("");
            txtGuiaRut.setText("");
            txtGuiaIdiomas.setText("");
            JOptionPane.showMessageDialog(this, "Guía agregado:\n" + guia.mostrarResumen());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Datos inválidos", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Muestra en el área de resultados el resumen de todas las entidades. */
    private void mostrarResumen() {
        if (gestor.getEntidades().isEmpty()) {
            areaResultados.setText("No hay entidades registradas.");
        } else {
            areaResultados.setText(gestor.generarListadoResumenes());
        }
    }
}