package model;

import util.Validador;

/**
 * Representa un tour que ofrece la agencia Llanquihue Tour.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 3.0
 */
public class Tour {
    private String nombre;
    private String tipo;
    private double precio;
    private int cupos;

    /**
     * Crea un tour validando cada dato.
     * @param nombre nombre del tour
     * @param tipo tipo de tour (gastronómico, lacustre, aventura, cultural)
     * @param precio precio en pesos chilenos (0 o más)
     * @param cupos cupos disponibles (0 o más)
     */
    public Tour(String nombre, String tipo, double precio, int cupos) {
        setNombre(nombre);
        setTipo(tipo);
        setPrecio(precio);
        setCupos(cupos);
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getPrecio() { return precio; }
    public int getCupos() { return cupos; }

    public void setNombre(String nombre) {
        this.nombre = Validador.textoNoVacio(nombre, "nombre");
    }

    public void setTipo(String tipo) {
        this.tipo = Validador.textoNoVacio(tipo, "tipo");
    }

    public void setPrecio(double precio) {
        this.precio = Validador.decimalNoNegativo(precio, "precio");
    }

    public void setCupos(int cupos) {
        this.cupos = Validador.enteroNoNegativo(cupos, "cupos");
    }

    @Override
    public String toString() {
        // Formato chileno: punto como separador de miles (ej: $35.000)
        String precioCLP = String.format("%,.0f", precio).replace(",", ".");
        return nombre + " | " + tipo + " | $" + precioCLP + " | Cupos: " + cupos;
    }
}