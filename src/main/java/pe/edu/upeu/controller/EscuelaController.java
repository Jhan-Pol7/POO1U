package pe.edu.upeu.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import pe.edu.upeu.enums.NivelEducativo;
import pe.edu.upeu.model.Escuela;
import pe.edu.upeu.service.EscuelaService;
import pe.edu.upeu.service.EscuelaServiceImpl;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

/**
 * CONTROLADOR: Actúa como intermediario entre la VISTA (FXML) y el MODELO/SERVICIO.
 * Captura los eventos de los botones y actualiza la interfaz gráfica.
 */
public class EscuelaController implements Initializable {

    // --- ELEMENTOS DE LA UI (Inyectados desde el FXML) ---
    
    @FXML private TextField txtClave, txtNombre, txtDireccion, txtMatricula;
    @FXML private ComboBox<NivelEducativo> cbNivel, cbFiltroNivel;
    @FXML private TableView<Escuela> tableEscuelas;
    @FXML private TableColumn<Escuela, String> colClave, colNombre;
    @FXML private TableColumn<Escuela, NivelEducativo> colNivel;
    @FXML private TableColumn<Escuela, Integer> colMatricula;

    // --- DEPENDENCIAS ---
    
    // Inyectamos el servicio interface, aplicando ABSTRACCIÓN
    private EscuelaService escuelaService;
    // Lista observable para que los cambios se reflejen automáticamente en el TableView
    private ObservableList<Escuela> listaObservableEscuelas;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // 1. Inicializamos nuestra capa de servicio
        escuelaService = new EscuelaServiceImpl();
        listaObservableEscuelas = FXCollections.observableArrayList();

        // 2. Cargamos los ComboBox con los valores del Enum (NivelEducativo)
        cbNivel.getItems().setAll(NivelEducativo.values());
        cbFiltroNivel.getItems().setAll(NivelEducativo.values());

        // 3. Configuramos las columnas para que lean las propiedades (getters) del objeto 'Escuela'
        // Esto asume que en Escuela existen metodos como getClaveCentroTrabajo(), getNombrePlantel(), etc.
        colClave.setCellValueFactory(new PropertyValueFactory<>("claveCentroTrabajo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombrePlantel"));
        colNivel.setCellValueFactory(new PropertyValueFactory<>("nivelEducativo"));
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matriculaTotal"));

        // 4. Asignamos la lista a la tabla
        tableEscuelas.setItems(listaObservableEscuelas);

        // 5. Agregamos un "Listener" a la tabla para que al darle clic a una fila, los datos pasen al formulario
        tableEscuelas.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> mostrarDetalles(newValue)
        );

        // 6. Refrescamos la tabla (inicialmente estará vacía, pero si hubieran datos los cargaría)
        actualizarTabla(escuelaService.listarEscuelas());
    }

    /**
     * Pone los datos de la escuela seleccionada en el formulario para poder editarla.
     */
    private void mostrarDetalles(Escuela escuela) {
        if (escuela != null) {
            txtClave.setText(escuela.getClaveCentroTrabajo());
            txtClave.setDisable(true); // Bloqueamos la clave porque no debe cambiar al editar
            txtNombre.setText(escuela.getNombrePlantel());
            txtDireccion.setText(escuela.getDireccion());
            cbNivel.setValue(escuela.getNivelEducativo());
            txtMatricula.setText(String.valueOf(escuela.getMatriculaTotal()));
        } else {
            limpiarFormulario(null);
        }
    }

    // --- EVENTOS DE BOTONES (CRUD) ---

    @FXML
    void guardarEscuela(ActionEvent event) {
        try {
            // Creamos un objeto, empaquetando los datos (Encapsulamiento)
            Escuela nueva = capturarDatosFormulario();
            
            // Enviamos el objeto a la capa de servicio
            escuelaService.registrarEscuela(nueva);
            
            // Si todo sale bien, actualizamos la tabla y mostramos éxito
            listarTodas(null);
            limpiarFormulario(null);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Éxito", "Escuela registrada correctamente.");
        } catch (Exception e) {
            mostrarMensaje(Alert.AlertType.ERROR, "Error de Validación", e.getMessage());
        }
    }

    @FXML
    void modificarEscuela(ActionEvent event) {
        try {
            Escuela escuelaModificada = capturarDatosFormulario();
            
            // Validamos que por lo menos existan datos
            if(escuelaModificada.getClaveCentroTrabajo().isEmpty()){
                throw new Exception("Seleccione una escuela de la tabla para actualizarla.");
            }

            escuelaService.actualizarEscuela(escuelaModificada);
            
            listarTodas(null);
            limpiarFormulario(null);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Éxito", "Escuela actualizada correctamente.");
        } catch (Exception e) {
            mostrarMensaje(Alert.AlertType.ERROR, "Error de Validación", e.getMessage());
        }
    }

    @FXML
    void eliminarEscuela(ActionEvent event) {
        try {
            // Se elimina usando la clave única
            String clave = txtClave.getText();
            if(clave == null || clave.isEmpty()){
                throw new Exception("Seleccione una escuela de la tabla para eliminarla.");
            }
            
            escuelaService.eliminarEscuela(clave);
            
            listarTodas(null);
            limpiarFormulario(null);
            mostrarMensaje(Alert.AlertType.INFORMATION, "Éxito", "Escuela eliminada del sistema.");
        } catch (Exception e) {
            mostrarMensaje(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    // --- EVENTOS DE FILTRADO ---

    @FXML
    void filtrarEscuelas(ActionEvent event) {
        NivelEducativo nivelSeleccionado = cbFiltroNivel.getValue();
        if (nivelSeleccionado != null) {
            List<Escuela> filtradas = escuelaService.filtrarPorNivel(nivelSeleccionado);
            actualizarTabla(filtradas);
        } else {
            mostrarMensaje(Alert.AlertType.WARNING, "Atención", "Seleccione un nivel para filtrar.");
        }
    }

    @FXML
    void listarTodas(ActionEvent event) {
        cbFiltroNivel.setValue(null);
        actualizarTabla(escuelaService.listarEscuelas());
    }

    // --- MÉTODOS AUXILIARES ---

    @FXML
    void limpiarFormulario(ActionEvent event) {
        txtClave.clear();
        txtClave.setDisable(false); // Volver a habilitar la clave para permitir nuevos registros
        txtNombre.clear();
        txtDireccion.clear();
        txtMatricula.clear();
        cbNivel.setValue(null);
        
        // Deseleccionar elemento de la tabla
        tableEscuelas.getSelectionModel().clearSelection();
    }

    /**
     * Construye y retorna un objeto Escuela leyendo los inputs de la interfaz.
     */
    private Escuela capturarDatosFormulario() throws Exception {
        int matricula = 0;
        try {
            // Intentamos convertir la matrícula a número entero
            if(!txtMatricula.getText().trim().isEmpty()){
                matricula = Integer.parseInt(txtMatricula.getText().trim());
            }
        } catch (NumberFormatException e) {
            throw new Exception("La matrícula debe ser un valor numérico válido.");
        }

        // Retornamos la nueva instancia
        return new Escuela(
                txtNombre.getText().trim(),
                txtDireccion.getText().trim(),
                txtClave.getText().trim(),
                cbNivel.getValue(),
                matricula
        );
    }

    private void actualizarTabla(List<Escuela> datos) {
        listaObservableEscuelas.clear();
        listaObservableEscuelas.addAll(datos);
    }

    private void mostrarMensaje(Alert.AlertType tipo, String titulo, String contenido) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }
}
