package model;

import util.Validador;

/**
 * Clase base para las personas vinculadas a la agencia.
 * Una Persona "tiene una" Direccion (composición).
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 3.0
 */
public class Persona {
    private String nombre;
    private String apellido;
    private String rut;
    private String telefono;
    private Direccion direccion;

    /**
     * Crea una persona validando cada dato.
     * @param nombre nombre
     * @param apellido apellido
     * @param rut RUT con formato XXXXXXXX-Y
     * @param telefono teléfono de contacto
     * @param direccion dirección de la persona (no puede ser nula)
     */
    public Persona(String nombre, String apellido, String rut, String telefono, Direccion direccion) {
        setNombre(nombre);
        setApellido(apellido);
        setRut(rut);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getRut() { return rut; }
    public String getTelefono() { return telefono; }
    public Direccion getDireccion() { return direccion; }

    /**
     * Entrega el nombre y el apellido juntos.
     * @return nombre completo
     */
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public void setNombre(String nombre) {
        this.nombre = Validador.textoNoVacio(nombre, "nombre");
    }

    public void setApellido(String apellido) {
        this.apellido = Validador.textoNoVacio(apellido, "apellido");
    }

    public void setRut(String rut) {
        this.rut = Validador.rutValido(rut);
    }

    public void setTelefono(String telefono) {
        this.telefono = Validador.textoNoVacio(telefono, "telefono");
    }

    public void setDireccion(Direccion direccion) {
        if (direccion == null) {
            throw new IllegalArgumentException("Debe ingresar una dirección válida");
        }
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return getNombreCompleto() + " | RUT: " + rut + " | Tel: " + telefono
                + " | Dirección: " + direccion;
    }
}