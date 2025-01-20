package controller.locataire;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import modele.Locataire;
import modele.dao.DaoLocataire;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.stream.Collectors;

public class ListeLocataireController {
    @FXML
    private TableView<Locataire> locataireTable;
    @FXML
    private TableColumn<Locataire, String> Nom;
    @FXML
    private TableColumn<Locataire, String> Prenom;
    @FXML
    private TableColumn<Locataire, String> Adresse;
    @FXML
    private TableColumn<Locataire, String> CP;
    @FXML
    private TableColumn<Locataire, String> Ville;
    @FXML
    private TableColumn<Locataire, String> Tel;
    @FXML
    private TableColumn<Locataire, String> Mail;
    @FXML
    private TableColumn<Locataire, String> DateNaissance;
    @FXML
    private TableColumn<Locataire, String> LieuNaissance;

    private DaoLocataire daoLocataire;

    // Fonction pour naviguer vers la page d'ajout de locataire
    public void openAjouterLocataire(ActionEvent actionEvent) {
        SceneManager.switchScene("Locataire/AjouterLocataire.fxml");
    }

    // Initialisation des colonnes de la table et chargement des locataires
    @FXML
    public void initialize() {
        daoLocataire = new DaoLocataire();

        Nom.setCellValueFactory(new PropertyValueFactory<>("Nom"));
        Prenom.setCellValueFactory(new PropertyValueFactory<>("Prenom"));
        Adresse.setCellValueFactory(new PropertyValueFactory<>("Adresse"));
        CP.setCellValueFactory(new PropertyValueFactory<>("CP"));
        Ville.setCellValueFactory(new PropertyValueFactory<>("Ville"));
        Tel.setCellValueFactory(new PropertyValueFactory<>("Telephone"));
        Mail.setCellValueFactory(new PropertyValueFactory<>("Email"));
        DateNaissance.setCellValueFactory(new PropertyValueFactory<>("DateNaissance"));
        LieuNaissance.setCellValueFactory(new PropertyValueFactory<>("LieuNaissance"));


        try {
            if (!daoLocataire.findAll().isEmpty()) {
                locataireTable.setItems(FXCollections.observableArrayList(daoLocataire.findAll().stream()
                        .collect(Collectors.toList())));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Gestion du double-clic sur un locataire
        locataireTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Locataire selectedLocataire = locataireTable.getSelectionModel().getSelectedItem();
                if (selectedLocataire != null) {
                    openLocataireDetails(selectedLocataire);
                }
            }
        });
    }

    // Fonction pour ouvrir les détails d'un locataire
    @FXML
    private void openLocataireDetails(Locataire locataire) {
        SceneManager.switchScene("Locataire/Locataire.fxml", controller -> {
            if (controller instanceof AfficherLocataireController) {
                ((AfficherLocataireController) controller).setLocataire(locataire);
            }
        });
    }

    // Fonction pour mettre à jour la liste des locataires
    @FXML
    private void updateTableLocataires(MouseEvent mouseEvent) {
        try {
            locataireTable.setItems(FXCollections.observableArrayList(daoLocataire.findAll()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
