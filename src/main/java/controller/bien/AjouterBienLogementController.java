package controller.bien;

import controller.PiecesEquipementsDialogController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import modele.Logement;
import modele.dao.DaoBien;
import modele.dao.DaoLogement;
import utils.SceneManager;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class AjouterBienLogementController extends AjouterBienController {

    @FXML
    private TextField equipementField;
    @FXML
    private TextField pieceField;
    @FXML
    private Spinner<Integer> nbPiecesSpinner;
    @FXML
    private Button equipementButton;
    private Logement logement;
    private DaoLogement daoLogement;

    public AjouterBienLogementController() {
        super();
        daoLogement = new DaoLogement();
    }

    public void initialize() {
        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1);
        nbPiecesSpinner.setValueFactory(valueFactory);
        nbPiecesSpinner.setEditable(true);
        logement = new Logement(nbPiecesSpinner.getValue());
        nbPiecesSpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
            logement.setNbPiece(newValue.intValue());
            pieceField.clear();
            equipementField.clear();
        });

        super.initialize();
    }

    @FXML
    private void ajouterEquipement(ActionEvent actionEvent) {
        try {
            System.out.println("ici3");
            pieceField.setDisable(false);
            equipementField.setDisable(false);
            equipementButton.setDisable(false);
            logement.setEquipement(pieceField.getText(), equipementField.getText());
            System.out.println("nbequiepement" +logement.getNbEquipements() + "nbpiece"+logement.getNbPiece());
            nbPiecesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(logement.getNbEquipements(), 100, nbPiecesSpinner.getValue()));
        } catch (IllegalArgumentException e) {
            SceneManager.showErrorDialog(e.getMessage());
        }
        pieceField.clear();
        equipementField.clear();

    }

    public void ajouterBien(ActionEvent actionEvent) {
        try {
            logement.setNbPiece(nbPiecesSpinner.getValue().intValue());
            logement.setBien(getBien());
            daoBien.create(getBien());
            daoLogement.create(logement);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        SceneManager.switchScene("Bien/ListeBien.fxml");
    }

    @FXML
    private void openPiecesEquipementsDialog() {
        PiecesEquipementsDialogController controller = SceneManager.showDialog(
                "Bien/Equipements.fxml", // Chemin du fichier FXML
                "Gestion des Pièces et Équipements", // Titre de la fenêtre
                null // Vous pouvez initialiser le contrôleur ici si nécessaire
        );

        if (controller != null) {
            // Traitez les données retournées
            Map<String, List<String>> piecesEquipements = controller.getPiecesEquipementsMap();
            piecesEquipements.forEach((piece, equipements) -> {
                System.out.println("Pièce : " + piece + ", Équipements : " + equipements);
            });
        }
    }

}