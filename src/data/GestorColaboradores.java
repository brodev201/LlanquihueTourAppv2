package data;

import model.Colaborador;
import model.Direccion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Lee los colaboradores (guías, operadores y proveedores) desde un archivo,
 * los guarda en una lista y permite buscarlos.
 * Formato de cada línea:
 * nombre;apellido;rut;telefono;calle;numero;comuna;region;rol;anosExperiencia
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 3.0
 */
public class GestorColaboradores {
    private List<Colaborador> listaColaboradores;

    /** Crea el gestor con la lista vacía. */
    public GestorColaboradores() {
        this.listaColaboradores = new ArrayList<>();
    }

    /**
     * Agrega un colaborador a la lista, evitando RUT repetidos.
     * @param colaborador colaborador a agregar
     * @throws IllegalArgumentException si es nulo o si el RUT ya existe
     */
    public void agregar(Colaborador colaborador) {
        if (colaborador == null) {
            throw new IllegalArgumentException("El colaborador no puede ser nulo.");
        }
        if (buscarPorRut(colaborador.getRut()) != null) {
            throw new IllegalArgumentException("Ya existe un colaborador con el RUT " + colaborador.getRut() + ".");
        }
        listaColaboradores.add(colaborador);
    }

    /**
     * Lee el archivo línea por línea y crea un Colaborador por cada línea válida.
     * Las líneas con problemas se avisan por consola y se saltan.
     * @param ruta ruta del archivo (ej: resources/colaboradores.csv)
     */
    public void cargarDesdeArchivo(String ruta) {
        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(";");
                if (partes.length != 10) {
                    System.out.println("Línea " + numeroLinea + " ignorada: se esperaban 10 datos.");
                    continue;
                }

                try {
                    // Primero creamos la dirección (el colaborador la necesita)
                    Direccion direccion = new Direccion(
                            partes[4],
                            Integer.parseInt(partes[5]),
                            partes[6],
                            partes[7]);

                    Colaborador colaborador = new Colaborador(
                            partes[0],
                            partes[1],
                            partes[2],
                            partes[3],
                            direccion,
                            partes[8],
                            Integer.parseInt(partes[9]));

                    agregar(colaborador);
                } catch (NumberFormatException e) {
                    System.out.println("Línea " + numeroLinea + " ignorada: número de calle o experiencia no son números.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Línea " + numeroLinea + " ignorada: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo '" + ruta + "': " + e.getMessage());
        }
    }

    /**
     * Entrega todos los colaboradores cargados.
     * @return lista de colaboradores
     */
    public List<Colaborador> obtenerTodos() {
        return listaColaboradores;
    }

    /**
     * Busca los colaboradores de un rol (ej: Guía).
     * @param rol rol a buscar (no distingue mayúsculas)
     * @return lista con los que coinciden (puede estar vacía)
     */
    public List<Colaborador> buscarPorRol(String rol) {
        List<Colaborador> encontrados = new ArrayList<>();
        for (Colaborador c : listaColaboradores) {
            if (c.getRol().equalsIgnoreCase(rol)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }

    /**
     * Busca un colaborador por su RUT.
     * @param rut RUT a buscar (ej: 11111111-1)
     * @return el colaborador, o null si no existe
     */
    public Colaborador buscarPorRut(String rut) {
        if (rut == null) {
            return null;
        }
        for (Colaborador c : listaColaboradores) {
            if (c.getRut().equalsIgnoreCase(rut.trim())) {
                return c;
            }
        }
        return null;
    }
}