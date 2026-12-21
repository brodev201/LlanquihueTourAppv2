package model;

import util.Validador;

/**
 * Guía turístico de la agencia: un recurso que acompaña los servicios.
 * Hereda nombre e identificador (RUT) de RecursoAgencia y agrega los idiomas
 * en los que atiende.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class GuiaTuristico extends RecursoAgencia {
    private String idiomas;

    /**
     * Crea un guía turístico validando cada dato.
     * @param nombre nombre del guía
     * @param rut RUT del guía (identificador)
     * @param idiomas idiomas en que atiende (ej: Español, Inglés)
     */
    public GuiaTuristico(String nombre, String rut, String idiomas) {
        super(nombre, rut);
        setIdiomas(idiomas);
    }

    public String getIdiomas() { return idiomas; }

    public void setIdiomas(String idiomas) {
        this.idiomas = Validador.textoNoVacio(idiomas, "idiomas");
    }

    /**
     * Valida que el identificador del guía sea un RUT con formato correcto.
     * Sobrescribe el método de RecursoAgencia, que solo comprueba que no esté vacío.
     * @param rut RUT del guía (formato 12345678-9)
     */
    @Override
    public void setIdentificador(String rut) {
        super.setIdentificador(Validador.rutValido(rut));
    }

    /**
     * Resumen del guía: tipo de recurso, nombre, RUT e idiomas.
     * @return texto con el resumen del guía turístico
     */
    @Override
    public String mostrarResumen() {
        return "Guía turístico: " + getNombre() + " | ID: " + getIdentificador()
                + " | Idiomas: " + idiomas;
    }

    @Override
    public String toString() {
        return "Guía turístico: " + super.toString() + " | Idiomas: " + idiomas;
    }
}