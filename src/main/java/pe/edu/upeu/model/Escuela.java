package pe.edu.upeu.model;

import pe.edu.upeu.enums.NivelEducativo;

/**
 * CLASE CONCRETA (Subclase): Demuestra la HERENCIA al extender de 'Institucion'.
 * Representa una escuela pública concreta en nuestro sistema.
 */
public class Escuela extends Institucion {
    
    // ATRIBUTOS PRIVADOS (ENCAPSULAMIENTO estricto)
    private String claveCentroTrabajo; // Única
    private NivelEducativo nivelEducativo;
    private int matriculaTotal;

    // Constructor vacío invocando al constructor de la clase padre (super)
    public Escuela() {
        super();
    }

    // Constructor completo inicializando atributos padre e hijo
    public Escuela(String nombrePlantel, String direccion, String claveCentroTrabajo, NivelEducativo nivelEducativo, int matriculaTotal) {
        // Llamada al constructor de la clase abstracta padre
        super(nombrePlantel, direccion); 
        this.claveCentroTrabajo = claveCentroTrabajo;
        this.nivelEducativo = nivelEducativo;
        this.matriculaTotal = matriculaTotal;
    }

    // --- MÉTODOS GETTERS Y SETTERS (Encapsulamiento) ---

    public String getClaveCentroTrabajo() {
        return claveCentroTrabajo;
    }

    public void setClaveCentroTrabajo(String claveCentroTrabajo) {
        this.claveCentroTrabajo = claveCentroTrabajo; // La clave única
    }

    public NivelEducativo getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(NivelEducativo nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public int getMatriculaTotal() {
        return matriculaTotal;
    }

    public void setMatriculaTotal(int matriculaTotal) {
        this.matriculaTotal = matriculaTotal;
    }

    /**
     * SOBRESCRITURA DE MÉTODOS (POLIMORFISMO)
     * Implementamos el método abstracto heredado de 'Institucion'.
     */
    @Override
    public String obtenerDescripcion() {
        return "Escuela [" + claveCentroTrabajo + "]: " + getNombrePlantel() + " - Nivel: " + nivelEducativo.getDescripcion();
    }
}
