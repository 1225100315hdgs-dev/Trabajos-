package edu.utng.app;
import edu.utng.dao.Conexion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Conexion.inicializarBaseDatos();
        Parent root = FXMLLoader.load(getClass().getResource("/edu/utng/view/libro_view.fxml"));
        primaryStage.setTitle("CRUD Libros - UTNG");
        primaryStage.setScene(new Scene(root, 500, 450));
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
