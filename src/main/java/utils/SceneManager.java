package utils;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Stack;
import java.util.function.Consumer;

public class SceneManager {
    private static Stage stage;
    private static Stack<String> sceneHistory = new Stack<>();

    public static void setStage(Stage stage) {
        SceneManager.stage = stage;
    }

    public static Stage getStage() {
        return stage;
    }

    public static void switchScene(String fxmlFile) {
        try {
            if (fxmlFile == null || fxmlFile.trim().isEmpty()) {
                throw new IllegalArgumentException("Le fichier FXML est invalide : " + fxmlFile);
            }

            // Ajouter la scène actuelle à l'historique uniquement si elle est différente de la nouvelle
            if (stage.getScene() != null) {
                    sceneHistory.push(fxmlFile);
                    System.out.println("Ajout à l'historique : " + fxmlFile);
            }

            // Charger la nouvelle scène
            URL resource = SceneManager.class.getResource("/vue/" + fxmlFile);
            if (resource == null) {
                throw new IllegalStateException("FXML file not found: /vue/" + fxmlFile);
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Scene scene = new Scene(loader.load());
            scene.setUserData(fxmlFile); // Définir le chemin actuel comme userData
            stage.setScene(scene);
            System.out.println("Chargement de la scène : " + fxmlFile);
            System.out.println("Historique actuel : " + sceneHistory);

        } catch (IOException e) {
            e.printStackTrace();
            showErrorDialog("Erreur lors du chargement de la scène : " + e.getMessage());
        }
    }



    public static void switchScene(String fxmlPath, Consumer<Object> controllerInitializer) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/vue/" + fxmlPath));
            Parent root = loader.load();
            Object controller = loader.getController();
            if (controllerInitializer != null) {
                controllerInitializer.accept(controller);
            }
            Stage stage = (Stage) getStage().getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }




    public static void goBack() {
        if (!sceneHistory.isEmpty()) {
            while (!sceneHistory.isEmpty()) {
                // Retirer la scène précédente de l'historique
                String previousScene = sceneHistory.pop();

                // Vérifier si la scène actuelle est la même que la scène retirée
                String currentScene = (String) stage.getScene().getUserData();
                if (!previousScene.equals(currentScene)) {
                    // Charger la scène précédente si elle est différente
                    switchScene(previousScene);
                    System.out.println("Retour à : " + previousScene);
                    return;
                }
            }
        } else {
            System.err.println("Aucune scène précédente disponible.");
        }
    }



    public static void loadInclude(Pane container, String fxmlPath) {
        try {
            // Charger le fichier FXML
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/vue/" +fxmlPath));
            Pane newContent = loader.load();

            // Effacer uniquement le contenu du conteneur
            container.getChildren().clear();

            // Ajouter le contenu chargé
            container.getChildren().add(newContent);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement du fichier FXML : " + fxmlPath);
        }
    }

    public static void showErrorDialog(String message) {
        // Exemple d'affichage d'une alerte
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("Champs manquants");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static <T> T showDialog(String fxmlFile, String title, Consumer<T> controllerInitializer) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/vue/" + fxmlFile));
            Parent root = loader.load();

            // Récupérer le contrôleur
            T controller = loader.getController();
            if (controllerInitializer != null) {
                controllerInitializer.accept(controller);
            }

            // Créer une nouvelle fenêtre
            Stage dialogStage = new Stage();
            dialogStage.setTitle(title);
            dialogStage.initOwner(getStage()); // Définir la fenêtre parente
            dialogStage.setScene(new Scene(root));
            dialogStage.setResizable(false);
            dialogStage.showAndWait();

            return controller; // Retourner le contrôleur pour récupérer les données, si nécessaire
        } catch (IOException e) {
            e.printStackTrace();
            showErrorDialog("Impossible de charger la fenêtre : " + fxmlFile);
            return null;
        }
    }

    public static void switchSceneWithData(String fxmlPath, Consumer<Object> controllerConsumer) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlPath));
            Parent root = loader.load();

            // Passer le contrôleur à la fonction consommateur
            Object controller = loader.getController();
            controllerConsumer.accept(controller);

            Scene scene = new Scene(root);
            Stage stage = getStage();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}