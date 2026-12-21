package data;

import exception.DatoInvalidoException;
import model.ColaboradorExterno;
import model.ExcursionCultural;
import model.GuiaTuristico;
import model.PaseoLacustre;
import model.Registrable;
import model.RutaGastronomica;
import model.Vehiculo;

/**
 * Clase utilitaria que convierte una línea de texto del archivo de entidades
 * en el objeto correspondiente.
 * Formato de cada línea: TIPO;dato1;dato2;dato3 (4 datos separados por ';').
 * Tipos válidos: RUTA, PASEO, EXCURSION, GUIA, VEHICULO y COLABORADOR.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class LectorEntidades {
    private static final int DATOS_POR_LINEA = 4;

    /**
     * Convierte una línea del archivo en una entidad Registrable.
     * @param linea línea con el formato TIPO;dato1;dato2;dato3
     * @return el objeto creado (ruta, paseo, excursión, guía, vehículo o colaborador)
     * @throws DatoInvalidoException si la línea no tiene 4 datos, el tipo no existe
     *         o algún dato no es válido
     */
    public static Registrable crearEntidad(String linea) {
        String[] partes = linea.split(";", -1);
        if (partes.length != DATOS_POR_LINEA) {
            throw new DatoInvalidoException("La línea debe tener " + DATOS_POR_LINEA
                    + " datos separados por ';' y tiene " + partes.length + ".");
        }

        String tipo = partes[0].trim().toUpperCase();
        String nombre = partes[1].trim();
        String dato2 = partes[2].trim();
        String dato3 = partes[3].trim();

        switch (tipo) {
            case "RUTA":
                return new RutaGastronomica(nombre, aEntero(dato2, "duración"), aEntero(dato3, "paradas"));
            case "PASEO":
                return new PaseoLacustre(nombre, aEntero(dato2, "duración"), dato3);
            case "EXCURSION":
                return new ExcursionCultural(nombre, aEntero(dato2, "duración"), dato3);
            case "GUIA":
                return new GuiaTuristico(nombre, dato2, dato3);
            case "VEHICULO":
                return new Vehiculo(nombre, dato2, aEntero(dato3, "capacidad"));
            case "COLABORADOR":
                return new ColaboradorExterno(nombre, dato2, dato3);
            default:
                throw new DatoInvalidoException("Tipo de entidad desconocido: '" + partes[0].trim() + "'.");
        }
    }

    /**
     * Convierte un texto en número entero; si no se puede, lanza una
     * DatoInvalidoException con un mensaje claro en vez del error técnico de Java.
     */
    private static int aEntero(String texto, String campo) {
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("El campo '" + campo + "' debe ser un número entero.");
        }
    }
}