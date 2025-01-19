package vue;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import utils.SceneManager;

import java.util.Objects;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            primaryStage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/maison.png"))));
            SceneManager.setStage(primaryStage);
            SceneManager.switchScene("Accueil.fxml");
            primaryStage.setTitle("Application JavaFX");
            primaryStage.setResizable(false);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur de l'application : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
