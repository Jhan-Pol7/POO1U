package pe.edu.upeu.service;

import pe.edu.upeu.model.Escuela;
import pe.edu.upeu.enums.NivelEducativo;
import java.util.List;

/**
 * INTERFAZ DE SERVICIO:
 * Muestra el principio de ABSTRACCIÓN separando el "QUÉ" debemos hacer 
 * del "CÓMO" lo vamos a hacer (que irá en la clase Impl).
 */
public interface EscuelaService {
    
    // Métodos (contratos) requeridos por el CRUD y la validación
    void registrarEscuela(Escuela escuela) throws Exception;
    
    List<Escuela> listarEscuelas();
    
    void actualizarEscuela(Escuela escuela) throws Exception;
    
    void eliminarEscuela(String clave) throws Exception;
    
    List<Escuela> filtrarPorNivel(NivelEducativo nivel);
}
