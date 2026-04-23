package pe.edu.upeu.service;

import pe.edu.upeu.model.Escuela;
import pe.edu.upeu.repository.EscuelaRepository;
import pe.edu.upeu.enums.NivelEducativo;
import java.util.List;

/**
 * IMPLEMENTACIÓN DEL SERVICIO:
 * Contiene la LÓGICA DE NEGOCIO (Validaciones) y delega la persistencia al Repository.
 * Aplica POLIMORFISMO implementando la interfaz 'EscuelaService'.
 */
public class EscuelaServiceImpl implements EscuelaService {

    // Dependencia del repositorio para manipular los datos
    private final EscuelaRepository repository;

    // Constructor que inicializa el repositorio
    public EscuelaServiceImpl() {
        this.repository = new EscuelaRepository();
    }

    @Override
    public void registrarEscuela(Escuela escuela) throws Exception {
        validarEscuela(escuela, true); // true = validamos clave duplicada al registrar
        repository.registrar(escuela);
    }

    @Override
    public List<Escuela> listarEscuelas() {
        return repository.listarTodos();
    }

    @Override
    public void actualizarEscuela(Escuela escuela) throws Exception {
        validarEscuela(escuela, false); // false = no validamos duplicado porque estamos actualizando la misma
        
        Escuela existente = repository.buscarPorClave(escuela.getClaveCentroTrabajo());
        if (existente == null) {
            throw new Exception("Escuela con clave " + escuela.getClaveCentroTrabajo() + " no fue encontrada.");
        }
        
        repository.actualizar(escuela);
    }

    @Override
    public void eliminarEscuela(String clave) throws Exception {
        if (clave == null || clave.trim().isEmpty()) {
            throw new Exception("Debe proporcionar una clave para eliminar.");
        }
        if (repository.buscarPorClave(clave) == null) {
            throw new Exception("La escuela no existe, no se puede eliminar.");
        }
        repository.eliminar(clave);
    }

    @Override
    public List<Escuela> filtrarPorNivel(NivelEducativo nivel) {
        return repository.filtrarPorNivel(nivel);
    }

    /**
     * MÉTODOS DE VALIDACIÓN PRIVADOS (Encapsulando reglas de negocio)
     */
    private void validarEscuela(Escuela escuela, boolean esRegistroNuevo) throws Exception {
        // Validar que los campos no estén vacíos
        if (escuela.getNombrePlantel() == null || escuela.getNombrePlantel().trim().isEmpty()) {
            throw new Exception("El nombre del plantel es requerido.");
        }
        if (escuela.getClaveCentroTrabajo() == null || escuela.getClaveCentroTrabajo().trim().isEmpty()) {
            throw new Exception("La clave del centro de trabajo es requerida.");
        }
        if (escuela.getDireccion() == null || escuela.getDireccion().trim().isEmpty()) {
            throw new Exception("La dirección es requerida.");
        }
        if (escuela.getNivelEducativo() == null) {
            throw new Exception("Debe seleccionar un nivel educativo.");
        }
        // Validar matrícula mayor a 0
        if (escuela.getMatriculaTotal() <= 0) {
            throw new Exception("La matrícula total debe ser mayor a 0.");
        }

        // Validar clave única (solo al registrar)
        if (esRegistroNuevo) {
            Escuela existente = repository.buscarPorClave(escuela.getClaveCentroTrabajo());
            if (existente != null) {
                throw new Exception("La clave ya existe. Ingrese una diferente.");
            }
        }
    }
}
