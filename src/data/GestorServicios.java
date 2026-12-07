package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

/**
 * Administra los servicios turísticos de la agencia Llanquihue Tour.
 * Guarda todos los servicios en una sola colección de tipo ServicioTuristico,
 * por lo que puede mezclar rutas gastronómicas, paseos lacustres y
 * excursiones culturales sin necesitar un atributo por cada uno.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 4.0
 */
public class GestorServicios {
    private final List<ServicioTuristico> servicios = new ArrayList<>();

    /**
     * Carga la lista con servicios de prueba creados manualmente:
     * dos rutas gastronómicas, dos paseos lacustres y dos excursiones culturales.
     * Si ya había servicios cargados, los reemplaza.
     */
    public void crearServiciosDePrueba() {
        servicios.clear();

        servicios.add(new RutaGastronomica("Ruta del Kuchen en Frutillar", 4, 3));
        servicios.add(new RutaGastronomica("Curanto en Calbuco", 3, 2));

        servicios.add(new PaseoLacustre("Paseo Lacustre Lago Llanquihue", 2, "Lancha"));
        servicios.add(new PaseoLacustre("Travesía Lago Todos los Santos", 3, "Catamarán"));

        servicios.add(new ExcursionCultural("Excursión Cultural Frutillar", 3, "Museo Colonial Alemán"));
        servicios.add(new ExcursionCultural("Ruta Patrimonial Puerto Varas", 2, "Iglesia del Sagrado Corazón"));
    }

    /**
     * Agrega un servicio a la lista.
     * @param servicio servicio a agregar (cualquier subclase de ServicioTuristico)
     * @throws IllegalArgumentException si el servicio es null
     */
    public void agregarServicio(ServicioTuristico servicio) {
        if (servicio == null) {
            throw new IllegalArgumentException("El servicio no puede ser null.");
        }
        servicios.add(servicio);
    }

    /**
     * Devuelve una copia de la lista de servicios, para que desde afuera
     * no se pueda modificar la lista interna del gestor.
     * @return copia de la lista de servicios
     */
    public List<ServicioTuristico> getServicios() {
        return new ArrayList<>(servicios);
    }
}