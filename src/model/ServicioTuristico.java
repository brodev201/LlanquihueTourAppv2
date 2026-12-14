package model;

import util.Validador;

/**
 * Superclase abstracta de los servicios turísticos de la agencia Llanquihue Tour.
 * Guarda los datos que comparten todos los servicios: nombre y duración.
 * Al ser abstracta no se puede instanciar directamente: solo existen servicios
 * concretos (RutaGastronomica, PaseoLacustre y ExcursionCultural), que heredan
 * estos datos y agregan los suyos.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public abstract class ServicioTuristico implements Registrable {
    private String nombre;
    private int duracionHoras;

    /**
     * Crea un servicio turístico validando cada dato.
     * Solo lo invocan las subclases mediante super(...).
     * @param nombre nombre del servicio
     * @param duracionHoras duración en horas (mayor que 0)
     */
    public ServicioTuristico(String nombre, int duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    public String getNombre() { return nombre; }
    public int getDuracionHoras() { return duracionHoras; }

    public void setNombre(String nombre) {
        this.nombre = Validador.textoNoVacio(nombre, "nombre");
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = Validador.enteroPositivo(duracionHoras, "duracionHoras");
    }

    /**
     * Muestra por consola la información común a todo servicio turístico.
     * Las subclases la sobrescriben (@Override) para agregar sus datos propios.
     */
    public void mostrarInformacion() {
        System.out.println("  Nombre: " + nombre);
        System.out.println("  Duración: " + duracionHoras + " h");
    }

    @Override
    public String toString() {
        return nombre + " | Duración: " + duracionHoras + " h";
    }
}