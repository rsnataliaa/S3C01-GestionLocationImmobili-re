package controller.batiment;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import modele.Batiment;
import modele.dao.DaoBatiment;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.stream.Collectors;

public class ListeBatimentController {
    @FXML
    private TableView<Batiment> batimentTable;
    @FXML
    private TableColumn<Batiment, String> IDBatiment;
    @FXML
    private TableColumn<Batiment, String> Adresse;
    @FXML
    private TableColumn<Batiment, String> CodePostal;
    @FXML
    private TableColumn<Batiment, String> Ville;
    @FXML
    private TableColumn<Batiment, String> DateConstruction;
    @FXML
    private ToggleSwitch actifSwitch;

    private DaoBatiment daoBatiment;
    public void openAjouterBatiment(ActionEvent actionEvent) {
        SceneManager.switchScene("Batiment/AjouterBatiment.fxml");
    }

    @FXML
    public void initialize() {
        daoBatiment = new DaoBatiment();
        IDBatiment.setCellValueFactory(new PropertyValueFactory<>("IDBatiment"));
        Adresse.setCellValueFactory(new PropertyValueFactory<>("Adresse"));
        CodePostal.setCellValueFactory(new PropertyValueFactory<>("codePostal"));
        Ville.setCellValueFactory(new PropertyValueFactory<>("Ville"));
        DateConstruction.setCellValueFactory(new PropertyValueFactory<>("DateConstruction"));
        try {
            if (!daoBatiment.findAll().isEmpty()) {
                batimentTable.setItems(FXCollections.observableArrayList(daoBatiment.findAll().stream()
                        .filter(Batiment::getBatActifON)
                        .collect(Collectors.toList())));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        batimentTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { // Vérifier un double-clic
                Batiment selectedBatiment = batimentTable.getSelectionModel().getSelectedItem();
                if (selectedBatiment != null) {
                    openBatimentDetails(selectedBatiment);
                }
            }
        });

    }

    @FXML
    private void openBatimentDetails(Batiment batiment) {
        SceneManager.switchScene("Batiment/AfficherBatiment.fxml", controller -> {
            if (controller instanceof AfficherBatimentController) {
                ((AfficherBatimentController) controller).setBatiment(batiment);
            }
        });
    }

    @FXML
    private void updateTableBatiments(MouseEvent mouseEvent) {
        try {
            if (actifSwitch.isSelected()) {
                batimentTable.setItems(FXCollections.observableArrayList(daoBatiment.findAll().stream()
                        .filter(Batiment::getBatActifON)
                        .collect(Collectors.toList())));
            } else {
                batimentTable.setItems(FXCollections.observableArrayList(
                        daoBatiment.findAll().stream()
                                .filter(batiment -> !batiment.getBatActifON()) // Inverse la condition pour obtenir les bâtiments "off"
                                .collect(Collectors.toList())
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
