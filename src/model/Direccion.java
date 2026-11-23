package model;

import util.Validador;

/**
 * Representa una dirección física (calle, número, comuna y región).
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 2.0
 */
public class Direccion {
    private String calle;
    private int numero;
    private String comuna;
    private String region;

    /**
     * Crea una dirección validando cada dato.
     * @param calle nombre de la calle
     * @param numero número de la dirección (mayor que 0)
     * @param comuna comuna
     * @param region región
     */
    public Direccion(String calle, int numero, String comuna, String region) {
        setCalle(calle);
        setNumero(numero);
        setComuna(comuna);
        setRegion(region);
    }

    public String getCalle() { return calle; }
    public int getNumero() { return numero; }
    public String getComuna() { return comuna; }
    public String getRegion() { return region; }

    public void setCalle(String calle) {
        this.calle = Validador.textoNoVacio(calle, "calle");
    }

    public void setNumero(int numero) {
        this.numero = Validador.enteroPositivo(numero, "numero");
    }

    public void setComuna(String comuna) {
        this.comuna = Validador.textoNoVacio(comuna, "comuna");
    }

    public void setRegion(String region) {
        this.region = Validador.textoNoVacio(region, "region");
    }

    @Override
    public String toString() {
        return calle + " " + numero + ", " + comuna + ", " + region;
    }
}