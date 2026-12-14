package model;

import util.Validador;

/**
 * Superclase abstracta de los recursos de la agencia Llanquihue Tour
 * (guías turísticos, vehículos y colaboradores externos).
 * Guarda los datos que comparten todos los recursos: nombre e identificador
 * (RUT, patente o código). No se puede instanciar directamente.
 * Cada subclase concreta debe implementar mostrarResumen(), contrato
 * heredado de la interfaz Registrable.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public abstract class RecursoAgencia implements Registrable {
    private String nombre;
    private String identificador;

    /**
     * Crea un recurso validando cada dato.
     * Solo lo invocan las subclases mediante super(...).
     * @param nombre nombre del recurso
     * @param identificador RUT, patente o código que identifica al recurso
     */
    public RecursoAgencia(String nombre, String identificador) {
        setNombre(nombre);
        setIdentificador(identificador);
    }

    public String getNombre() { return nombre; }
    public String getIdentificador() { return identificador; }

    public void setNombre(String nombre) {
        this.nombre = Validador.textoNoVacio(nombre, "nombre");
    }

    public void setIdentificador(String identificador) {
        this.identificador = Validador.textoNoVacio(identificador, "identificador");
    }

    @Override
    public String toString() {
        return nombre + " | ID: " + identificador;
    }
}