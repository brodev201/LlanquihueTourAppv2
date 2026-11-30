package ui;

import data.GestorColaboradores;
import data.GestorTours;
import model.Colaborador;
import model.Tour;

import java.util.List;

/**
 * Demostración de la Semana 5: carga tours y colaboradores desde archivos,
 * los recorre, los filtra y los busca, mostrando los resultados por consola.
 * Los filtros y las búsquedas están en los gestores (GestorTours y GestorColaboradores).
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 3.0
 */
public class MainS5 {
    public static void main(String[] args) {

        System.out.println("*AGENCIA LLANQUIHUE TOUR*");

        // ---------- PARTE 1: TOURS ----------
        GestorTours gestorTours = new GestorTours();
        gestorTours.cargarDesdeArchivo("resources/tours.txt");
        List<Tour> todos = gestorTours.obtenerTodos();

        if (todos.isEmpty()) {
            System.out.println("No hay tours. Revisa el archivo resources/tours.txt");
            return;
        }

        System.out.println("\n-CATÁLOGO DE TOURS-");
        mostrarTours(todos);

        // Filtro 1: tours gastronómicos (lo hace el gestor)
        System.out.println("\n*Tours de tipo gastronómico:");
        mostrarTours(gestorTours.filtrarPorTipo("gastronómico"));

        // Filtro 2: gastronómicos con cupos disponibles (lo hace el gestor)
        System.out.println("\n*Tours de tipo gastronómico con cupos disponibles:");
        mostrarTours(gestorTours.filtrarPorTipoConCupos("gastronómico"));

        // ---------- PARTE 2: COLABORADORES ----------
        System.out.println("\n-RED DE COLABORADORES-");
        GestorColaboradores gestorColab = new GestorColaboradores();
        gestorColab.cargarDesdeArchivo("resources/colaboradores.csv");
        List<Colaborador> colaboradores = gestorColab.obtenerTodos();

        if (colaboradores.isEmpty()) {
            System.out.println("No hay colaboradores. Revisa el archivo resources/colaboradores.csv");
            return;
        }
        mostrarColaboradores(colaboradores);

        // Búsqueda 1: por rol
        System.out.println("\n*Colaboradores con rol Guía:");
        mostrarColaboradores(gestorColab.buscarPorRol("Guía"));

        // Búsqueda 2: por RUT (uno que existe y uno que no)
        System.out.println("\n*Búsqueda por RUT 44444444-4:");
        mostrarResultadoRut(gestorColab.buscarPorRut("44444444-4"));

        System.out.println("\n*Búsqueda por RUT 99999999-9:");
        mostrarResultadoRut(gestorColab.buscarPorRut("99999999-9"));
    }

    /**
     * Imprime una lista de tours. Si está vacía, muestra un aviso.
     * @param lista tours a mostrar
     */
    private static void mostrarTours(List<Tour> lista) {
        if (lista.isEmpty()) {
            System.out.println("No se encontraron tours con esa condición.");
            return;
        }
        for (Tour t : lista) {
            System.out.println(t);
        }
        System.out.println("Total encontrados: " + lista.size());
    }

    /**
     * Imprime una lista de colaboradores. Si está vacía, muestra un aviso.
     * @param lista colaboradores a mostrar
     */
    private static void mostrarColaboradores(List<Colaborador> lista) {
        if (lista.isEmpty()) {
            System.out.println("No se encontraron colaboradores con esa condición.");
            return;
        }
        for (Colaborador c : lista) {
            System.out.println(c);
        }
        System.out.println("Total encontrados: " + lista.size());
    }

    /**
     * Imprime el resultado de una búsqueda por RUT.
     * @param colaborador colaborador encontrado, o null si no existe
     */
    private static void mostrarResultadoRut(Colaborador colaborador) {
        if (colaborador == null) {
            System.out.println("No existe un colaborador con ese RUT.");
        } else {
            System.out.println(colaborador);
        }
    }
}