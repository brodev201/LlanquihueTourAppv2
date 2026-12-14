package ui;

import javax.swing.SwingUtilities;

/**
 * Clase principal de la Semana 8: punto de entrada del sistema.
 * Abre la interfaz gráfica (VentanaPrincipal), desde donde se ingresan
 * guías turísticos, vehículos y colaboradores externos, y se muestra el
 * resumen de las entidades registradas.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("*AGENCIA LLANQUIHUE TOUR*");
        System.out.println("Abriendo la interfaz gráfica...");

        // Swing recomienda crear y mostrar la ventana desde su propio hilo
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}