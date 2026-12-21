package ui;

import data.GestorEntidades;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

import java.io.IOException;
import java.util.List;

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

import model.RecursoAgencia;
import model.Registrable;
import javax.swing.JComboBox;

/**
 * Ventana principal de la agencia Llanquihue Tour (interfaz gráfica básica).
 * Permite ingresar tres tipos de entidades (guía turístico, vehículo y
 * colaborador externo) mediante formularios y mostrar por pantalla el resumen
 * de las entidades registradas, usando el método mostrarResumen()
 * implementado desde la interfaz Registrable.
 * Los datos no se guardan en archivos: viven solo mientras la ventana está abierta.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class VentanaPrincipal extends JFrame {
    private static final String RUTA_ARCHIVO = "resources/entidades.txt";
    private final GestorEntidades gestor = new GestorEntidades();
    private final JTextArea areaResultados = new JTextArea();

    // Controles de búsqueda y filtro
    private final JTextField txtBusqueda = new JTextField(14);
    private final JComboBox<String> cmbTipo = new JComboBox<>(new String[] {
            GestorEntidades.TIPO_TODOS,
            GestorEntidades.TIPO_SERVICIOS,
            GestorEntidades.TIPO_GUIAS,
            GestorEntidades.TIPO_VEHICULOS,
            GestorEntidades.TIPO_COLABORADORES});

    // Campos del formulario de guía turístico
    private final JTextField txtGuiaNombre = new JTextField();
    private final JTextField txtGuiaRut = new JTextField();
    private final JTextField txtGuiaIdiomas = new JTextField();

    // Campos del formulario de vehículo
    private final JTextField txtVehiculoNombre = new JTextField();
    private final JTextField txtVehiculoPatente = new JTextField();
    private final JTextField txtVehiculoCapacidad = new JTextField();

    // Campos del formulario de colaborador externo
    private final JTextField txtColaboradorNombre = new JTextField();
    private final JTextField txtColaboradorRut = new JTextField();
    private final JTextField txtColaboradorEmpresa = new JTextField();

    /**
     * Arma la ventana: pestañas de ingreso arriba, resultados al centro
     * y botones de acción abajo.
     */
    public VentanaPrincipal() {
        super("Llanquihue Tour - Gestión de entidades");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 560);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Guía turístico", crearPanelGuia());
        pestanas.addTab("Vehículo", crearPanelVehiculo());
        pestanas.addTab("Colaborador externo", crearPanelColaborador());
        add(pestanas, BorderLayout.NORTH);

        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        add(crearPanelInferior(), BorderLayout.SOUTH);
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

    /** Crea el formulario de ingreso de un vehículo. */
    private JPanel crearPanelVehiculo() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Descripción:"));
        panel.add(txtVehiculoNombre);
        panel.add(new JLabel("Patente:"));
        panel.add(txtVehiculoPatente);
        panel.add(new JLabel("Capacidad (pasajeros):"));
        panel.add(txtVehiculoCapacidad);

        JButton btnAgregar = new JButton("Agregar vehículo");
        btnAgregar.addActionListener(e -> agregarVehiculo());
        panel.add(new JLabel(""));
        panel.add(btnAgregar);
        return panel;
    }

    /** Crea el formulario de ingreso de un colaborador externo. */
    private JPanel crearPanelColaborador() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Nombre:"));
        panel.add(txtColaboradorNombre);
        panel.add(new JLabel("RUT:"));
        panel.add(txtColaboradorRut);
        panel.add(new JLabel("Empresa:"));
        panel.add(txtColaboradorEmpresa);

        JButton btnAgregar = new JButton("Agregar colaborador");
        btnAgregar.addActionListener(e -> agregarColaborador());
        panel.add(new JLabel(""));
        panel.add(btnAgregar);
        return panel;
    }

    /** Agrupa, en la parte inferior, la fila de búsqueda y filtro y la fila de botones. */
    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.add(crearPanelBusqueda());
        panel.add(crearPanelBotones());
        return panel;
    }

    /** Crea la fila con el buscador por identificador y el filtro por tipo. */
    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel();

        JButton btnBuscar = new JButton("Buscar por RUT o patente");
        btnBuscar.addActionListener(e -> buscar());

        JButton btnFiltrar = new JButton("Filtrar");
        btnFiltrar.addActionListener(e -> filtrar());

        panel.add(new JLabel("Identificador:"));
        panel.add(txtBusqueda);
        panel.add(btnBuscar);
        panel.add(new JLabel("Tipo:"));
        panel.add(cmbTipo);
        panel.add(btnFiltrar);
        return panel;
    }

    /** Crea los botones de acción que se ven siempre, bajo el área de resultados. */
    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();

        JButton btnCargar = new JButton("Cargar desde archivo");
        JButton btnResumen = new JButton("Mostrar resumen");
        JButton btnEstadisticas = new JButton("Estadísticas");

        btnCargar.addActionListener(e -> cargarDesdeArchivo());
        btnResumen.addActionListener(e -> mostrarResumen());
        btnEstadisticas.addActionListener(e -> areaResultados.setText(gestor.generarEstadisticas()));

        panel.add(btnCargar);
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
            mostrarError(ex.getMessage());
        }
    }

    /**
     * Crea un vehículo con los datos del formulario y lo agrega al gestor.
     * La capacidad se convierte de texto a número; si no es un entero válido
     * se avisa al usuario (NumberFormatException se atrapa antes que
     * IllegalArgumentException, porque es su subclase).
     */
    private void agregarVehiculo() {
        try {
            int capacidad = Integer.parseInt(txtVehiculoCapacidad.getText().trim());
            Vehiculo vehiculo = new Vehiculo(
                    txtVehiculoNombre.getText().trim(),
                    txtVehiculoPatente.getText().trim(),
                    capacidad);
            gestor.agregarEntidad(vehiculo);

            txtVehiculoNombre.setText("");
            txtVehiculoPatente.setText("");
            txtVehiculoCapacidad.setText("");
            JOptionPane.showMessageDialog(this, "Vehículo agregado:\n" + vehiculo.mostrarResumen());
        } catch (NumberFormatException ex) {
            mostrarError("La capacidad debe ser un número entero.");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    /**
     * Crea un colaborador externo con los datos del formulario y lo agrega al gestor.
     * Si algún dato es inválido, muestra el mensaje de error del Validador.
     */
    private void agregarColaborador() {
        try {
            ColaboradorExterno colaborador = new ColaboradorExterno(
                    txtColaboradorNombre.getText().trim(),
                    txtColaboradorRut.getText().trim(),
                    txtColaboradorEmpresa.getText().trim());
            gestor.agregarEntidad(colaborador);

            txtColaboradorNombre.setText("");
            txtColaboradorRut.setText("");
            txtColaboradorEmpresa.setText("");
            JOptionPane.showMessageDialog(this, "Colaborador agregado:\n" + colaborador.mostrarResumen());
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    /**
     * Carga las entidades desde el archivo de texto. Si ya hay registros, pide
     * confirmación antes de reemplazarlos. Al terminar informa cuántas entidades
     * se cargaron y cuáles líneas del archivo se ignoraron.
     */
    private void cargarDesdeArchivo() {
        if (!gestor.getEntidades().isEmpty()) {
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "Se reemplazarán los registros actuales. ¿Continuar?",
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {
            List<String> errores = gestor.cargarDesdeArchivo(RUTA_ARCHIVO);
            mostrarResumen();

            String mensaje = "Se cargaron " + gestor.getEntidades().size() + " entidades.";
            if (errores.isEmpty()) {
                JOptionPane.showMessageDialog(this, mensaje);
            } else {
                JOptionPane.showMessageDialog(this,
                        mensaje + "\nLíneas ignoradas:\n" + String.join("\n", errores),
                        "Carga con observaciones", JOptionPane.WARNING_MESSAGE);
            }
        } catch (IOException ex) {
            mostrarError("No se pudo leer el archivo " + RUTA_ARCHIVO + ".\n"
                    + "Verifica que exista y que el programa se ejecute desde la carpeta raíz del proyecto.");
        }
    }

    /**
     * Busca un recurso por su RUT o patente y muestra su resumen en el área de
     * resultados. Si no existe, lo informa.
     */
    private void buscar() {
        String texto = txtBusqueda.getText().trim();
        if (texto.isEmpty()) {
            mostrarError("Ingresa un RUT o una patente para buscar.");
            return;
        }

        RecursoAgencia recurso = gestor.buscarPorIdentificador(texto);
        if (recurso == null) {
            areaResultados.setText("No se encontró ningún registro con el identificador '" + texto + "'.");
        } else {
            areaResultados.setText("Resultado de la búsqueda:\n" + recurso.mostrarResumen());
        }
    }

    /** Muestra en el área de resultados solo las entidades del tipo elegido en la lista. */
    private void filtrar() {
        String tipo = (String) cmbTipo.getSelectedItem();
        List<Registrable> filtradas = gestor.filtrarPorTipo(tipo);
        if (filtradas.isEmpty()) {
            areaResultados.setText("No hay entidades de tipo '" + tipo + "'.");
        } else {
            areaResultados.setText(gestor.generarListadoResumenes(filtradas));
        }
    }

    /** Muestra un cuadro de mensaje de error con el texto recibido. */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Datos inválidos", JOptionPane.ERROR_MESSAGE);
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