package model;

import util.Validador;

/**
 * Paseo lacustre: un servicio turístico que se realiza en embarcación.
 * Hereda nombre y duración de ServicioTuristico y agrega el tipo de embarcación.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    /**
     * Crea un paseo lacustre validando cada dato.
     * @param nombre nombre del paseo
     * @param duracionHoras duración en horas (mayor que 0)
     * @param tipoEmbarcacion tipo de embarcación (ej: lancha, catamarán, velero)
     */
    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    public String getTipoEmbarcacion() { return tipoEmbarcacion; }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = Validador.textoNoVacio(tipoEmbarcacion, "tipoEmbarcacion");
    }

    /**
     * Muestra la información del paseo: tipo de servicio, datos comunes
     * (reutilizados con super) y el tipo de embarcación.
     */
    @Override
    public void mostrarInformacion() {
        System.out.println("Paseo lacustre");
        super.mostrarInformacion();
        System.out.println("  Embarcación: " + tipoEmbarcacion);
    }

    /**
     * Resumen del paseo: tipo de servicio, nombre, duración y embarcación.
     * @return texto con el resumen del paseo lacustre
     */
    @Override
    public String mostrarResumen() {
        return "Paseo lacustre: " + getNombre() + " | " + getDuracionHoras()
                + " h | Embarcación: " + tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return "Paseo lacustre: " + super.toString() + " | Embarcación: " + tipoEmbarcacion;
    }
}