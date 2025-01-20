package controller.bien;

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
    private Spinner<Integer> nbPiecesSpinner;
    @FXML
    private Logement logement;
    private DaoLogement daoLogement;

    public AjouterBienLogementController() {
        super();
        daoLogement = new DaoLogement();
    }

    public void initialize() {
        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1);
        nbPiecesSpinner.setValueFactory(valueFactory);
        nbPiecesSpinner.valueProperty().addListener((observable, oldValue, newValue) -> {
            int nbPiecesExistantes = logement.getEquipements().size(); // Nombre de pièces déjà ajoutées
            if (newValue < nbPiecesExistantes) {
                // Rétablir la valeur précédente immédiatement
                nbPiecesSpinner.getValueFactory().setValue(oldValue);
            }
        });

        // Initialiser le logement avec la valeur actuelle du Spinner
        logement = new Logement(nbPiecesSpinner.getValue());

        // Appeler l'initialisation de la classe parente
        super.initialize();
    }

    private void updateMinPieces() {
        int nbPiecesExistantes = logement.getEquipements().size(); // Récupère le nombre actuel de pièces
        int currentValue = nbPiecesSpinner.getValue(); // Valeur actuelle du Spinner

        // Ajuste la valeur minimale du Spinner
        nbPiecesSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(nbPiecesExistantes, 100, currentValue)
        );

        // Si la valeur actuelle est inférieure au minimum, la corrige
        if (currentValue < nbPiecesExistantes) {
            nbPiecesSpinner.getValueFactory().setValue(nbPiecesExistantes);
        }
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
                "Bien/Equipements.fxml",
                "Gestion des Pièces et Équipements",
                dialogController -> {
                    // Définir les équipements existants (si disponibles)
                    dialogController.setEquipements(logement.getEquipements());
                    dialogController.setMaxPieces(nbPiecesSpinner.getValue().intValue());
                    int nbPiecesExistantes = logement.getEquipements().size();

                    nbPiecesSpinner.setValueFactory(
                            new SpinnerValueFactory.IntegerSpinnerValueFactory(nbPiecesExistantes, 100, nbPiecesSpinner.getValue())
                    );
                    dialogController.setOnEquipementChanged(this::updateMinPieces);
                }
        );

        if (controller != null) {
            Map<String, List<String>> piecesEquipements = controller.getPiecesEquipementsMap();
            logement.setEquipements(piecesEquipements);

            updateMinPieces();

            piecesEquipements.forEach((piece, equipements) -> {
                System.out.println("Pièce : " + piece + ", Équipements : " + equipements);
            });
        }
    }

}