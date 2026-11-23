package model;

import util.Validador;

/**
 * Persona que colabora con la agencia: guía, operador o proveedor.
 * Hereda todo de Persona y agrega su rol y sus años de experiencia.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 2.0
 */
public class Colaborador extends Persona {
    private String rol;
    private int anosExperiencia;

    /**
     * Crea un colaborador validando cada dato.
     * @param nombre nombre
     * @param apellido apellido
     * @param rut RUT con formato XXXXXXXX-Y
     * @param telefono teléfono de contacto
     * @param direccion dirección (no puede ser nula)
     * @param rol rol en la agencia (Guía, Operador o Proveedor)
     * @param anosExperiencia años de experiencia (0 o más)
     */
    public Colaborador(String nombre, String apellido, String rut, String telefono,
                       Direccion direccion, String rol, int anosExperiencia) {
        super(nombre, apellido, rut, telefono, direccion);
        setRol(rol);
        setAnosExperiencia(anosExperiencia);
    }

    public String getRol() { return rol; }
    public int getAnosExperiencia() { return anosExperiencia; }

    public void setRol(String rol) {
        this.rol = Validador.textoNoVacio(rol, "rol");
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = Validador.enteroNoNegativo(anosExperiencia, "anosExperiencia");
    }

    @Override
    public String toString() {
        return super.toString() + " | Rol: " + rol + " | Experiencia: " + anosExperiencia + " años";
    }
}