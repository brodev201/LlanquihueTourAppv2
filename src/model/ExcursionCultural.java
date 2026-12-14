package model;

import util.Validador;

/**
 * Excursión cultural: un servicio turístico que visita un lugar histórico.
 * Hereda nombre y duración de ServicioTuristico y agrega el lugar histórico.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    /**
     * Crea una excursión cultural validando cada dato.
     * @param nombre nombre de la excursión
     * @param duracionHoras duración en horas (mayor que 0)
     * @param lugarHistorico lugar histórico que se visita
     */
    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        setLugarHistorico(lugarHistorico);
    }

    public String getLugarHistorico() { return lugarHistorico; }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = Validador.textoNoVacio(lugarHistorico, "lugarHistorico");
    }

    /**
     * Muestra la información de la excursión: tipo de servicio, datos comunes
     * (reutilizados con super) y el lugar histórico.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("Excursión cultural");
        super.mostrarInformacion();
        System.out.println("  Lugar histórico: " + lugarHistorico);
    }

    /**
     * Resumen de la excursión: tipo de servicio, nombre, duración y lugar histórico.
     * @return texto con el resumen de la excursión cultural
     */
    @Override
    public String mostrarResumen() {
        return "Excursión cultural: " + getNombre() + " | " + getDuracionHoras()
                + " h | Lugar: " + lugarHistorico;
    }

    @Override
    public String toString() {
        return "Excursión cultural: " + super.toString() + " | Lugar histórico: " + lugarHistorico;
    }
}