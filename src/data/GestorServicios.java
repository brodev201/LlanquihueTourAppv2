package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

/**
 * Crea los servicios turísticos de prueba de la agencia Llanquihue Tour:
 * dos rutas gastronómicas, dos paseos lacustres y dos excursiones culturales.
 * Primero se llama a crearServiciosDePrueba() y luego se obtienen con los getters.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 3.0
 */
public class GestorServicios {
    private RutaGastronomica ruta1;
    private RutaGastronomica ruta2;
    private PaseoLacustre paseo1;
    private PaseoLacustre paseo2;
    private ExcursionCultural excursion1;
    private ExcursionCultural excursion2;

    /**
     * Crea 2 objetos de cada subclase y los guarda en los atributos del gestor.
     */
    public void crearServiciosDePrueba() {
        ruta1 = new RutaGastronomica("Ruta del Kuchen en Frutillar", 4, 3);
        ruta2 = new RutaGastronomica("Curanto en Calbuco", 3, 2);

        paseo1 = new PaseoLacustre("Paseo Lacustre Lago Llanquihue", 2, "Lancha");
        paseo2 = new PaseoLacustre("Travesía Lago Todos los Santos", 3, "Catamarán");

        excursion1 = new ExcursionCultural("Excursión Cultural Frutillar", 3, "Museo Colonial Alemán");
        excursion2 = new ExcursionCultural("Ruta Patrimonial Puerto Varas", 2, "Iglesia del Sagrado Corazón");
    }

    public RutaGastronomica getRuta1() { return ruta1; }
    public RutaGastronomica getRuta2() { return ruta2; }
    public PaseoLacustre getPaseo1() { return paseo1; }
    public PaseoLacustre getPaseo2() { return paseo2; }
    public ExcursionCultural getExcursion1() { return excursion1; }
    public ExcursionCultural getExcursion2() { return excursion2; }
}