package data;

import exception.RegistroDuplicadoException;
import model.ColaboradorExterno;
import model.ExcursionCultural;
import model.GuiaTuristico;
import model.PaseoLacustre;
import model.RecursoAgencia;
import model.Registrable;
import model.RutaGastronomica;
import model.ServicioTuristico;
import model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Administra las entidades gestionables de la agencia Llanquihue Tour.
 * Guarda en una sola colección genérica objetos de distintas clases que
 * implementan Registrable (servicios, guías, vehículos y colaboradores externos),
 * los recorre con un bucle for-each y usa instanceof para aplicar lógica
 * diferenciada según el tipo real de cada objeto.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class GestorEntidades {
    private final List<Registrable> entidades = new ArrayList<>();

    /**
     * Carga la colección con entidades de prueba creadas manualmente,
     * mezclando a propósito objetos de distintas clases.
     * Si ya había entidades cargadas, las reemplaza.
     */
    public void cargarEntidadesDePrueba() {
        entidades.clear();

        entidades.add(new RutaGastronomica("Ruta del Kuchen en Frutillar", 4, 3));
        entidades.add(new GuiaTuristico("Dick Grayson", "11111111-1", "Español, Inglés"));
        entidades.add(new Vehiculo("Van Mercedes Sprinter", "ABCD-12", 15));
        entidades.add(new PaseoLacustre("Paseo Lacustre Lago Llanquihue", 2, "Lancha"));
        entidades.add(new ColaboradorExterno("Lucius Fox", "22222222-2", "Transportes Lago Sur"));
        entidades.add(new ExcursionCultural("Excursión Cultural Frutillar", 3, "Museo Colonial Alemán"));
        entidades.add(new GuiaTuristico("Barbara Gordon", "33333333-3", "Español, Francés"));
        entidades.add(new Vehiculo("Minibús Hyundai County", "EFGH-34", 25));
        entidades.add(new ColaboradorExterno("Alfred Pennyworth", "44444444-4", "Catering Patagonia"));
    }

    /**
     * Agrega una entidad a la colección.
     * Si la entidad es un recurso (guía, vehículo o colaborador externo) y su
     * identificador ya existe en la colección, no se agrega.
     * @param entidad cualquier objeto que implemente Registrable
     * @throws IllegalArgumentException si la entidad es null
     * @throws RegistroDuplicadoException si ya existe un recurso con el mismo identificador
     */
    public void agregarEntidad(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("La entidad no puede ser null.");
        }

        // Solo los recursos tienen identificador; los servicios no se comparan
        if (entidad instanceof RecursoAgencia) {
            RecursoAgencia nuevo = (RecursoAgencia) entidad;
            for (Registrable existente : entidades) {
                if (existente instanceof RecursoAgencia) {
                    RecursoAgencia recurso = (RecursoAgencia) existente;
                    if (recurso.getIdentificador().equalsIgnoreCase(nuevo.getIdentificador())) {
                        throw new RegistroDuplicadoException("Ya existe un registro con el identificador '"
                                + recurso.getIdentificador() + "' (" + recurso.getNombre() + ").");
                    }
                }
            }
        }
        entidades.add(entidad);
    }

    /**
     * Devuelve una copia de la colección, para proteger la lista interna.
     * @return copia de la lista de entidades
     */
    public List<Registrable> getEntidades() {
        return new ArrayList<>(entidades);
    }

    /**
     * Recorre la colección con for-each y arma un listado numerado con el
     * resumen de cada entidad. Es polimorfismo: cada objeto ejecuta su propio
     * mostrarResumen() sin que el gestor sepa de qué clase es.
     * @return texto con un resumen por línea
     */
    public String generarListadoResumenes() {
        StringBuilder listado = new StringBuilder();
        int numero = 1;
        for (Registrable entidad : entidades) {
            listado.append(numero).append(". ").append(entidad.mostrarResumen()).append("\n");
            numero++;
        }
        return listado.toString();
    }

    /**
     * Recorre la colección y usa instanceof para identificar el tipo real de
     * cada objeto y aplicar una lógica distinta: suma horas de servicios,
     * junta idiomas de guías, suma la capacidad de vehículos y junta las
     * empresas de los colaboradores externos.
     * @return texto con las estadísticas por tipo de entidad
     */
    public String generarEstadisticas() {
        int servicios = 0;
        int horasTotales = 0;
        int capacidadTotal = 0;
        List<String> idiomasGuias = new ArrayList<>();
        List<String> empresas = new ArrayList<>();
        int vehiculos = 0;

        for (Registrable entidad : entidades) {
            if (entidad instanceof ServicioTuristico) {
                ServicioTuristico servicio = (ServicioTuristico) entidad;
                servicios++;
                horasTotales += servicio.getDuracionHoras();
            } else if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                idiomasGuias.add(guia.getIdiomas());
            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                vehiculos++;
                capacidadTotal += vehiculo.getCapacidadPasajeros();
            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                empresas.add(colaborador.getEmpresa());
            }
        }

        return "Total de entidades: " + entidades.size() + "\n"
                + "Servicios turísticos: " + servicios + " (duración total: " + horasTotales + " h)\n"
                + "Guías turísticos: " + idiomasGuias.size() + " (idiomas: " + String.join(" / ", idiomasGuias) + ")\n"
                + "Vehículos: " + vehiculos + " (capacidad total: " + capacidadTotal + " pasajeros)\n"
                + "Colaboradores externos: " + empresas.size() + " (empresas: " + String.join(", ", empresas) + ")\n";
    }
}