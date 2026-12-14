package model;

/**
 * Contrato común de las entidades gestionables de la agencia Llanquihue Tour.
 * Toda clase que implemente esta interfaz debe saber entregar un resumen
 * de sí misma, lo que permite guardar objetos muy distintos (servicios,
 * guías, vehículos, colaboradores) en una misma colección y tratarlos igual.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 5.0
 */
public interface Registrable {

    /**
     * Entrega un resumen de la entidad, personalizado según su tipo.
     * Cada clase que implemente la interfaz define cómo se arma este resumen.
     * @return texto con el resumen de la entidad
     */
    String mostrarResumen();
}