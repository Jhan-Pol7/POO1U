package pe.edu.upeu.enums;

/**
 * Enumeración para los niveles educativos disponibles.
 * Esto ayuda a restringir los valores permitidos, dándole integridad a los datos.
 */
public enum NivelEducativo {
    PREESCOLAR("Preescolar"),
    PRIMARIA("Primaria"),
    SECUNDARIA("Secundaria"),
    PREPARATORIA("Preparatoria");

    private final String descripcion;

    // Constructor privado para el enum
    NivelEducativo(String descripcion) {
        this.descripcion = descripcion;
    }

    // Método getter para obtener el nombre legible en los ComboBox
    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return this.descripcion;
    }
}
