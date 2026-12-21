package data;

import exception.RegistroDuplicadoException;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.RecursoAgencia;
import model.Registrable;
import model.ServicioTuristico;
import model.Vehiculo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Administra las entidades gestionables de la agencia Llanquihue Tour.
 * Guarda en una sola colección genérica objetos de distintas clases que
 * implementan Registrable (servicios, guías, vehículos y colaboradores externos).
 * Permite cargarlas desde un archivo de texto, agregarlas validando duplicados,
 * buscarlas por identificador, filtrarlas por tipo y usar instanceof para aplicar
 * lógica diferenciada según el tipo real de cada objeto.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class GestorEntidades {
    public static final String TIPO_TODOS = "Todos";
    public static final String TIPO_SERVICIOS = "Servicios turísticos";
    public static final String TIPO_GUIAS = "Guías turísticos";
    public static final String TIPO_VEHICULOS = "Vehículos";
    public static final String TIPO_COLABORADORES = "Colaboradores externos";

    private final List<Registrable> entidades = new ArrayList<>();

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
            RecursoAgencia existente = buscarPorIdentificador(nuevo.getIdentificador());
            if (existente != null) {
                throw new RegistroDuplicadoException("Ya existe un registro con el identificador '"
                        + existente.getIdentificador() + "' (" + existente.getNombre() + ").");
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
     * Carga las entidades desde un archivo de texto, reemplazando las actuales.
     * Equivale a cargarDesdeArchivo(ruta, true).
     * @param ruta ruta del archivo (ej: resources/entidades.txt)
     * @return lista de mensajes con las líneas que se ignoraron y por qué
     * @throws IOException si el archivo no se puede leer
     */
    public List<String> cargarDesdeArchivo(String ruta) throws IOException {
        return cargarDesdeArchivo(ruta, true);
    }

    /**
     * Carga las entidades desde un archivo de texto, una por línea.
     * Cada línea válida se agrega con agregarEntidad(), que rechaza duplicados.
     * Las líneas inválidas no detienen la carga: se anotan y se continúa.
     * @param ruta ruta del archivo (ej: resources/entidades.txt)
     * @param reemplazar true para borrar antes las entidades actuales, false para agregar a las existentes
     * @return lista de mensajes con las líneas que se ignoraron y por qué
     * @throws IOException si el archivo no se puede leer
     */
    public List<String> cargarDesdeArchivo(String ruta, boolean reemplazar) throws IOException {
        List<String> errores = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8))) {
            // Solo se borra una vez que el archivo se abrió correctamente
            if (reemplazar) {
                entidades.clear();
            }

            String linea;
            int numeroLinea = 0;
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                try {
                    agregarEntidad(LectorEntidades.crearEntidad(linea));
                } catch (IllegalArgumentException ex) {
                    // Atrapa DatoInvalidoException y RegistroDuplicadoException
                    errores.add("Línea " + numeroLinea + " ignorada: " + ex.getMessage());
                }
            }
        }
        return errores;
    }

    /**
     * Busca un recurso (guía, vehículo o colaborador externo) por su identificador
     * (RUT o patente), sin distinguir mayúsculas de minúsculas.
     * @param identificador RUT o patente a buscar
     * @return el recurso encontrado, o null si no existe
     */
    public RecursoAgencia buscarPorIdentificador(String identificador) {
        if (identificador == null) {
            return null;
        }
        for (Registrable entidad : entidades) {
            if (entidad instanceof RecursoAgencia) {
                RecursoAgencia recurso = (RecursoAgencia) entidad;
                if (recurso.getIdentificador().equalsIgnoreCase(identificador.trim())) {
                    return recurso;
                }
            }
        }
        return null;
    }

    /**
     * Filtra las entidades según su tipo real, usando instanceof.
     * @param tipo una de las constantes TIPO_* de esta clase
     * @return nueva lista con las entidades de ese tipo (todas si el tipo es TIPO_TODOS)
     */
    public List<Registrable> filtrarPorTipo(String tipo) {
        List<Registrable> resultado = new ArrayList<>();
        for (Registrable entidad : entidades) {
            if (tipo.equals(TIPO_TODOS)
                    || (tipo.equals(TIPO_SERVICIOS) && entidad instanceof ServicioTuristico)
                    || (tipo.equals(TIPO_GUIAS) && entidad instanceof GuiaTuristico)
                    || (tipo.equals(TIPO_VEHICULOS) && entidad instanceof Vehiculo)
                    || (tipo.equals(TIPO_COLABORADORES) && entidad instanceof ColaboradorExterno)) {
                resultado.add(entidad);
            }
        }
        return resultado;
    }

    /**
     * Arma un listado numerado con el resumen de todas las entidades registradas.
     * @return texto con un resumen por línea
     */
    public String generarListadoResumenes() {
        return generarListadoResumenes(entidades);
    }

    /**
     * Recorre una lista con for-each y arma un listado numerado con el resumen
     * de cada entidad. Es polimorfismo: cada objeto ejecuta su propio
     * mostrarResumen() sin que el gestor sepa de qué clase es.
     * @param lista entidades a mostrar (por ejemplo, el resultado de un filtro)
     * @return texto con un resumen por línea
     */
    public String generarListadoResumenes(List<Registrable> lista) {
        StringBuilder listado = new StringBuilder();
        int numero = 1;
        for (Registrable entidad : lista) {
            listado.append(numero).append(". ").append(entidad.mostrarResumen()).append("\n");
            numero++;
        }
        return listado.toString();
    }

    /**
     * Recorre la colección y usa instanceof para identificar el tipo real de
     * cada objeto y aplicar una lógica distinta: suma las horas de los servicios,
     * junta los idiomas de los guías, suma la capacidad de los vehículos y junta
     * las empresas de los colaboradores externos.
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