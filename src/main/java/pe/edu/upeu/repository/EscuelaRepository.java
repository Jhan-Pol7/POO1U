package pe.edu.upeu.repository;

import pe.edu.upeu.model.Escuela;
import pe.edu.upeu.enums.NivelEducativo;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CAPA REPOSITORIO (Persistencia y manejo de datos).
 * Aquí usamos una colección (ArrayList) para almacenar en memoria.
 */
public class EscuelaRepository {
    
    // Almacenamiento en memoria usando Colecciones
    private List<Escuela> listaEscuelas;

    public EscuelaRepository() {
        // Inicializamos la lista vacía
        this.listaEscuelas = new ArrayList<>();
    }

    /**
     * Agrega una nueva escuela a la lista.
     */
    public void registrar(Escuela escuela) {
        listaEscuelas.add(escuela);
    }

    /**
     * Retorna todas las escuelas.
     */
    public List<Escuela> listarTodos() {
        return listaEscuelas;
    }

    /**
     * Busca una escuela por su clave de centro de trabajo.
     * Retorna la escuela si la encuentra, o null si no.
     */
    public Escuela buscarPorClave(String clave) {
        for (Escuela e : listaEscuelas) {
            if (e.getClaveCentroTrabajo().equals(clave)) {
                return e; // Se encontró
            }
        }
        return null; // No se encontró
    }

    /**
     * Actualiza los datos de una escuela existente basándose en su clave.
     */
    public void actualizar(Escuela escuelaActualizada) {
        for (int i = 0; i < listaEscuelas.size(); i++) {
            if (listaEscuelas.get(i).getClaveCentroTrabajo().equals(escuelaActualizada.getClaveCentroTrabajo())) {
                listaEscuelas.set(i, escuelaActualizada); // Reemplazamos
                return;
            }
        }
    }

    /**
     * Elimina una escuela por su clave usando streams/if en el ArrayList.
     */
    public void eliminar(String clave) {
        listaEscuelas.removeIf(e -> e.getClaveCentroTrabajo().equals(clave));
    }

    /**
     * Filtra la lista de escuelas por su NivelEducativo.
     */
    public List<Escuela> filtrarPorNivel(NivelEducativo nivel) {
        // Usamos API Stream para filtrar fácilmente
        return listaEscuelas.stream()
                .filter(e -> e.getNivelEducativo() == nivel)
                .collect(Collectors.toList());
    }
}
