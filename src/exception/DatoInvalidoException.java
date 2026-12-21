package exception;

/**
 * Excepción personalizada que se lanza cuando un dato del sistema no cumple
 * las reglas de validación (texto vacío, número fuera de rango, RUT con
 * formato incorrecto, etc.).
 * Extiende IllegalArgumentException, por lo que puede atraparse tanto de
 * forma específica como con un catch de IllegalArgumentException.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class DatoInvalidoException extends IllegalArgumentException {

    /**
     * Crea la excepción con un mensaje que explica qué dato es inválido.
     * @param mensaje descripción del error de validación
     */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}