package pe.edu.upeu.model;

/**
 * CLASE BASE (Superclase): Aplicación del concepto de ABSTRACCIÓN y pilar para la HERENCIA.
 * 'Institucion' es abstracta porque no instanciaremos instituciones genéricas, 
 * solo tipos específicos como 'Escuela'.
 */
public abstract class Institucion {
    // PROTECTED: Permite que las clases hijas accedan directamente si es necesario,
    // aunque lo ideal es usar los getters y setters (Encapsulamiento).
    protected String nombrePlantel;
    protected String direccion;

    // Constructor vacío
    public Institucion() {
    }

    // Constructor con parámetros
    public Institucion(String nombrePlantel, String direccion) {
        this.nombrePlantel = nombrePlantel;
        this.direccion = direccion;
    }

    // METODOS GETTERS Y SETTERS (ENCAPSULAMIENTO)
    // Nos permite controlar cómo se accede y se modifica la información.

    public String getNombrePlantel() {
        return nombrePlantel;
    }

    public void setNombrePlantel(String nombrePlantel) {
        this.nombrePlantel = nombrePlantel;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Método abstracto aplicando POLIMORFISMO en diseño.
     * Toda clase hija debe definir cómo se describe a sí misma.
     */
    public abstract String obtenerDescripcion();
}
