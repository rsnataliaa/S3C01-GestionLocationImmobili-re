package utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Stack;

public class SceneManager {
    private static Stage stage;
    private static Stack<String> sceneHistory = new Stack<>();

    public static void setStage(Stage stage) {
        SceneManager.stage = stage;
    }

    public static void switchScene(String fxmlFile) {
        try {
            if (stage.getScene() != null) {
                sceneHistory.push(stage.getScene().getRoot().getId());
                System.out.println(stage.getScene().getRoot().getId());
            }

            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/vue/" + fxmlFile));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void goBack() {
        if (!sceneHistory.isEmpty()) {

            String previousScene = sceneHistory.pop();
            System.out.println(previousScene);
            switchScene(previousScene); // Charger la scène précédente
        } else {
            System.out.println("Aucune scène précédente disponible.");
        }
    }
}