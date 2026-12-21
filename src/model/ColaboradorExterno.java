package model;

import util.Validador;

/**
 * Colaborador externo de la agencia: persona que trabaja para una empresa
 * proveedora (alimentación, transporte, alojamiento) y colabora con los servicios.
 * Hereda nombre e identificador (RUT) de RecursoAgencia y agrega la empresa
 * a la que pertenece.
 *
 * @author Benjamín Rodríguez Rodríguez
 * @version 6.0
 */
public class ColaboradorExterno extends RecursoAgencia {
    private String empresa;

    /**
     * Crea un colaborador externo validando cada dato.
     * @param nombre nombre del colaborador
     * @param rut RUT del colaborador (identificador)
     * @param empresa empresa externa a la que pertenece
     */
    public ColaboradorExterno(String nombre, String rut, String empresa) {
        super(nombre, rut);
        setEmpresa(empresa);
    }

    public String getEmpresa() { return empresa; }

    public void setEmpresa(String empresa) {
        this.empresa = Validador.textoNoVacio(empresa, "empresa");
    }

    /**
     * Valida que el identificador del colaborador sea un RUT con formato correcto.
     * Sobrescribe el método de RecursoAgencia, que solo comprueba que no esté vacío.
     * @param rut RUT del colaborador (formato 12345678-9)
     */
    @Override
    public void setIdentificador(String rut) {
        super.setIdentificador(Validador.rutValido(rut));
    }

    /**
     * Resumen del colaborador: tipo de recurso, nombre, RUT y empresa.
     * @return texto con el resumen del colaborador externo
     */
    @Override
    public String mostrarResumen() {
        return "Colaborador externo: " + getNombre() + " | ID: " + getIdentificador()
                + " | Empresa: " + empresa;
    }

    @Override
    public String toString() {
        return "Colaborador externo: " + super.toString() + " | Empresa: " + empresa;
    }
}