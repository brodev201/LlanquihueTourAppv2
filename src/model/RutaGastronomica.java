package model;

import util.Validador;

/**
 * Ruta gastronómica: un servicio turístico que recorre varias paradas.
 * Hereda nombre y duración de ServicioTuristico y agrega el número de paradas.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    /**
     * Crea una ruta gastronómica validando cada dato.
     * @param nombre nombre de la ruta
     * @param duracionHoras duración en horas (mayor que 0)
     * @param numeroDeParadas cantidad de paradas (mayor que 0)
     */
    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        setNumeroDeParadas(numeroDeParadas);
    }

    public int getNumeroDeParadas() { return numeroDeParadas; }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = Validador.enteroPositivo(numeroDeParadas, "numeroDeParadas");
    }

    /**
     * Muestra la información de la ruta: tipo de servicio, datos comunes
     * (reutilizados con super) y el número de paradas.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("Ruta gastronómica");
        super.mostrarInformacion();
        System.out.println("  Paradas: " + numeroDeParadas);
    }

    /**
     * Resumen de la ruta: tipo de servicio, nombre, duración y paradas.
     * @return texto con el resumen de la ruta gastronómica
     */
    @Override
    public String mostrarResumen() {
        return "Ruta gastronómica: " + getNombre() + " | " + getDuracionHoras()
                + " h | " + numeroDeParadas + " paradas";
    }

    @Override
    public String toString() {
        return "Ruta gastronómica: " + super.toString() + " | Paradas: " + numeroDeParadas;
    }
}