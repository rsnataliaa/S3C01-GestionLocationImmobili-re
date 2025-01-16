package controller.batiment;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import modele.Batiment;
import modele.dao.DaoBatiment;
import utils.SceneManager;

import java.sql.SQLException;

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
            batimentTable.setItems(FXCollections.observableArrayList(daoBatiment.findAll()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    private ObservableList<Batiment> getBatiments() {
//        ObservableList<Batiment> list = FXCollections.observableArrayList();
//        try {
//            for (Batiment batiment : daoBatiment.findAll()) {
//                list.add(batiment);
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return list;
//    }
}
