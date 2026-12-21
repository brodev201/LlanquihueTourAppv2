package util;

import exception.DatoInvalidoException;

/**
 * Validaciones sencillas que reutilizan las demás clases del proyecto.
 * Así evitamos repetir las mismas comprobaciones en cada clase.
 * Cuando un dato no es válido, lanzan DatoInvalidoException.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class Validador {

    /**
     * Comprueba que un texto no sea nulo ni esté vacío.
     * @param valor texto a revisar
     * @param campo nombre del dato (se usa en el mensaje de error)
     * @return el texto sin espacios sobrantes al inicio y al final
     * @throws DatoInvalidoException si el texto es nulo o está vacío
     */
    public static String textoNoVacio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + campo + "' no puede estar vacío.");
        }
        return valor.trim();
    }

    /**
     * Comprueba que un número entero sea mayor que 0.
     * @param valor número a revisar
     * @param campo nombre del dato (se usa en el mensaje de error)
     * @return el mismo número, si es válido
     * @throws DatoInvalidoException si el número es 0 o negativo
     */
    public static int enteroPositivo(int valor, String campo) {
        if (valor <= 0) {
            throw new DatoInvalidoException("El campo '" + campo + "' debe ser mayor que 0.");
        }
        return valor;
    }

    /**
     * Comprueba que un número entero no sea negativo (0 o más).
     * @param valor número a revisar
     * @param campo nombre del dato (se usa en el mensaje de error)
     * @return el mismo número, si es válido
     * @throws DatoInvalidoException si el número es negativo
     */
    public static int enteroNoNegativo(int valor, String campo) {
        if (valor < 0) {
            throw new DatoInvalidoException("El campo '" + campo + "' no puede ser negativo.");
        }
        return valor;
    }

    /**
     * Comprueba que un número decimal no sea negativo (0 o más).
     * @param valor número a revisar
     * @param campo nombre del dato (se usa en el mensaje de error)
     * @return el mismo número, si es válido
     * @throws DatoInvalidoException si el número es negativo
     */
    public static double decimalNoNegativo(double valor, String campo) {
        if (valor < 0) {
            throw new DatoInvalidoException("El campo '" + campo + "' no puede ser negativo.");
        }
        return valor;
    }

    /**
     * Comprueba que el RUT tenga el formato XXXXXXXX-Y.
     * @param rut RUT a revisar
     * @return el RUT con la letra K en mayúscula
     * @throws DatoInvalidoException si el RUT está vacío o no tiene un formato válido
     */
    public static String rutValido(String rut) {
        String limpio = textoNoVacio(rut, "rut");
        if (!limpio.matches("[0-9]+-[0-9kK]")) {
            throw new DatoInvalidoException("El RUT '" + limpio + "' no tiene un formato válido (ej: 12345678-9).");
        }
        return limpio.toUpperCase();
    }
}