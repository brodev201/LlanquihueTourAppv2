package ui;

import data.GestorServicios;
import model.ServicioTuristico;

import java.util.List;

/**
 * Clase principal de la Semana 7: obtiene la lista de servicios turísticos
 * desde el gestor y la recorre con un solo for-each, llamando a
 * mostrarInformacion() desde una referencia de tipo ServicioTuristico.
 * Cada objeto ejecuta la versión de su propia subclase (polimorfismo).
 * La demostración de la Semana 5 (tours y colaboradores) está en MainS5.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 4.0
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("*AGENCIA LLANQUIHUE TOUR*");
        // El gestor carga los 6 servicios de prueba en una sola lista
        GestorServicios gestor = new GestorServicios();
        gestor.crearServiciosDePrueba();

        // El gestor entrega la lista completa de servicios
        List<ServicioTuristico> servicios = gestor.getServicios();

        System.out.println("\nTotal de servicios: " + servicios.size() + "\n");

        // Un solo for-each: la variable es del tipo de la superclase,
        // pero cada objeto ejecuta su propio mostrarInformacion()
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
            System.out.println();
        }
        // PRUEBA TEMPORAL PASO 8 (se borra después)
        model.Registrable vehiculo = new model.Vehiculo("Van Mercedes Sprinter", "ABCD-12", 15);
        System.out.println(vehiculo.mostrarResumen());
        try {
            new model.Vehiculo("Van", "ABCD-12", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
    }
}