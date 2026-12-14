package model;

import util.Validador;

/**
 * Vehículo de la agencia: un recurso que traslada a los pasajeros.
 * Hereda nombre (descripción) e identificador (patente) de RecursoAgencia
 * y agrega la capacidad de pasajeros.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public class Vehiculo extends RecursoAgencia {
    private int capacidadPasajeros;

    /**
     * Crea un vehículo validando cada dato.
     * @param nombre descripción del vehículo (ej: Van Mercedes Sprinter)
     * @param patente patente del vehículo (identificador)
     * @param capacidadPasajeros cantidad de pasajeros que transporta (mayor que 0)
     */
    public Vehiculo(String nombre, String patente, int capacidadPasajeros) {
        super(nombre, patente);
        setCapacidadPasajeros(capacidadPasajeros);
    }

    public int getCapacidadPasajeros() { return capacidadPasajeros; }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = Validador.enteroPositivo(capacidadPasajeros, "capacidadPasajeros");
    }

    /**
     * Resumen del vehículo: tipo de recurso, descripción, patente y capacidad.
     * @return texto con el resumen del vehículo
     */
    @Override
    public String mostrarResumen() {
        return "Vehículo: " + getNombre() + " | ID: " + getIdentificador()
                + " | Capacidad: " + capacidadPasajeros + " pasajeros";
    }

    @Override
    public String toString() {
        return "Vehículo: " + super.toString() + " | Capacidad: " + capacidadPasajeros;
    }
}