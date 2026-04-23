package pe.edu.upeu;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * CLASE PRINCIPAL (ENTRY POINT)
 * Inicia la aplicación JavaFX, carga la vista FXML y la muestra en la ventana (Stage).
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Cargar el archivo FXML (La vista)
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("escuela_view.fxml"));
        Parent root = fxmlLoader.load();
        
        // Crear la escena con la vista cargada
        Scene scene = new Scene(root, 900, 600);
        
        // Configurar la ventana principal (Stage)
        stage.setTitle("Gestión de Escuelas Públicas - CRUD POO");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // Llama internamente al método start() de JavaFX
        launch(args);
    }
}
