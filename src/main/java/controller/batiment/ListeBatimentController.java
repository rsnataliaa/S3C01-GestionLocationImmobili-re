package controller.batiment;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import modele.Batiment;
import utils.SceneManager;

import javax.swing.text.TableView;

public class ListeBatimentController {
    @FXML
    private TableView batimentTable;

    public void openAjouterBatiment(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AjouterBatiment.fxml");
    }

    @FXML
    public void initialize() {
        // Configurer les colonnes pour qu'elles utilisent les propriétés du modèle
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));

        // Remplir la TableView avec des données
        batimentTable.setItems(getPeople());

    }
    private ObservableList<Person> getPeople() {
        return FXCollections.observableArrayList(
                new Person("Alice", 30),
                new Person("Bob", 25),
                new Person("Charlie", 35)
        );
    }


}
