package ui;

import data.GestorServicios;
import model.ServicioTuristico;

/**
 * Clase principal de la Semana 6: crea los servicios turísticos de prueba
 * y los muestra por consola con su método toString().
 * La demostración de la Semana 5 (tours y colaboradores) está en MainS5.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 3.0
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("*AGENCIA LLANQUIHUE TOUR*");
        System.out.println("-JERARQUÍA DE SERVICIOS TURÍSTICOS-");

        // El gestor crea los 6 servicios de prueba (2 de cada subclase)
        GestorServicios gestor = new GestorServicios();
        gestor.crearServiciosDePrueba();

        System.out.println("\nRutas gastronómicas:");
        System.out.println(gestor.getRuta1());
        System.out.println(gestor.getRuta2());

        System.out.println("\nPaseos lacustres:");
        System.out.println(gestor.getPaseo1());
        System.out.println(gestor.getPaseo2());

        System.out.println("\nExcursiones culturales:");
        System.out.println(gestor.getExcursion1());
        System.out.println(gestor.getExcursion2());

        // Polimorfismo: variables del tipo de la superclase,
        // pero cada objeto usa el toString() de su propia subclase
        System.out.println("\nVistos como ServicioTuristico (cada uno usa su propio toString):");
        ServicioTuristico servicio1 = gestor.getRuta1();
        ServicioTuristico servicio2 = gestor.getPaseo1();
        ServicioTuristico servicio3 = gestor.getExcursion1();
        System.out.println(servicio1);
        System.out.println(servicio2);
        System.out.println(servicio3);
    }
}