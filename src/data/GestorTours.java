package data;

import model.Tour;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee los tours desde un archivo de texto, los guarda en una lista y permite filtrarlos.
 * Cada línea del archivo debe tener el formato: nombre;tipo;precio;cupos
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 3.0
 */
public class GestorTours {
    private List<Tour> listaTours;

    /** Crea el gestor con la lista de tours vacía. */
    public GestorTours() {
        this.listaTours = new ArrayList<>();
    }

    /**
     * Lee el archivo línea por línea y crea un Tour por cada línea válida.
     * Las líneas con problemas se avisan por consola y se saltan.
     * @param ruta ruta del archivo (ej: resources/tours.txt)
     */
    public void cargarDesdeArchivo(String ruta) {
        // try-with-resources: cierra el archivo automáticamente al terminar
        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                // Saltamos las líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // Separamos la línea en sus datos
                String[] partes = linea.split(";");
                if (partes.length != 4) {
                    System.out.println("Línea " + numeroLinea + " ignorada: se esperaban 4 datos.");
                    continue;
                }

                try {
                    String nombre = partes[0];
                    String tipo = partes[1];
                    double precio = Double.parseDouble(partes[2]);
                    int cupos = Integer.parseInt(partes[3]);
                    listaTours.add(new Tour(nombre, tipo, precio, cupos));
                } catch (NumberFormatException e) {
                    System.out.println("Línea " + numeroLinea + " ignorada: precio o cupos no son números.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Línea " + numeroLinea + " ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo '" + ruta + "': " + e.getMessage());
        }
    }

    /**
     * Entrega todos los tours cargados.
     * @return lista de tours
     */
    public List<Tour> obtenerTodos() {
        return listaTours;
    }

    /**
     * Filtra los tours de un tipo (ej: gastronómico).
     * @param tipo tipo a buscar (no distingue mayúsculas)
     * @return lista con los tours de ese tipo (puede estar vacía)
     */
    public List<Tour> filtrarPorTipo(String tipo) {
        List<Tour> encontrados = new ArrayList<>();
        for (Tour t : listaTours) {
            if (t.getTipo().equalsIgnoreCase(tipo)) {
                encontrados.add(t);
            }
        }
        return encontrados;
    }

    /**
     * Filtra los tours de un tipo que todavía tienen cupos disponibles.
     * @param tipo tipo a buscar (no distingue mayúsculas)
     * @return lista con los tours de ese tipo y con cupos mayores que 0 (puede estar vacía)
     */
    public List<Tour> filtrarPorTipoConCupos(String tipo) {
        List<Tour> encontrados = new ArrayList<>();
        for (Tour t : listaTours) {
            if (t.getTipo().equalsIgnoreCase(tipo) && t.getCupos() > 0) {
                encontrados.add(t);
            }
        }
        return encontrados;
    }
}