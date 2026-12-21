package exception;

/**
 * Excepción personalizada que se lanza cuando se intenta registrar una entidad
 * cuyo identificador (RUT o patente) ya existe en el sistema.
 * Extiende IllegalArgumentException, por lo que las pantallas que ya atrapan
 * ese tipo de error también la muestran sin cambios.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class RegistroDuplicadoException extends IllegalArgumentException {

    /**
     * Crea la excepción con un mensaje que indica qué identificador está repetido.
     * @param mensaje descripción del duplicado
     */
    public RegistroDuplicadoException(String mensaje) {
        super(mensaje);
    }
}