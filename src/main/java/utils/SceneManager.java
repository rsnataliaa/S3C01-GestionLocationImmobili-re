package utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Stack;

public class SceneManager {
    private static Stage stage;
    private static Stack<String> sceneHistory = new Stack<>();

    public static void setStage(Stage stage) {
        SceneManager.stage = stage;
    }

    public static void switchScene(String fxmlFile) {
        try {
            // Vérifiez que le fichier fxmlFile n'est pas null
            if (fxmlFile == null || fxmlFile.trim().isEmpty()) {
                throw new IllegalArgumentException("Le fichier FXML est invalide : " + fxmlFile);
            }

            // Ajouter la scène actuelle à l'historique si elle existe
            if (stage.getScene() != null) {
                String currentFXML = (String) stage.getScene().getUserData(); // Stockez le fichier actuel
                if (currentFXML != null) {
                    sceneHistory.push(currentFXML);
                }
            }

            // Charger la nouvelle scène
            URL resource = SceneManager.class.getResource("/vue/" + fxmlFile);
            if (resource == null) {
                throw new IllegalStateException("FXML file not found: /vue/" + fxmlFile);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Scene scene = new Scene(loader.load());
            scene.setUserData(fxmlFile); // Enregistrez le fichier FXML chargé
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