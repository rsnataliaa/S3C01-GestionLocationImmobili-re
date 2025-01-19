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
    private DaoBien daoBien;

    public AjouterBienLogementController() {
        super();
        daoLogement = new DaoLogement();
        daoBien = new DaoBien();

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
            System.out.println(logement.getNbPiece());
            System.out.println(logement.getNbEquipements());
            if (logement.getNbPiece() <= logement.getNbEquipements() ) {
                pieceField.setDisable(true);
                equipementField.setDisable(true);
                equipementButton.setDisable(true);

            } else {
                pieceField.setDisable(false);
                equipementField.setDisable(false);
                equipementButton.setDisable(false);
            }
        });
        super.initialize();
    }

    @FXML
    private void ajouterEquipement(ActionEvent actionEvent) {
        if (logement.getNbPiece() == logement.getNbEquipements()+1) {
            pieceField.setDisable(true);
            equipementField.setDisable(true);
            equipementButton.setDisable(true);
            logement.setEquipement(pieceField.getText(), equipementField.getText());
        } else {
            pieceField.setDisable(false);
            equipementField.setDisable(false);
            equipementButton.setDisable(false);
            logement.setEquipement(pieceField.getText(), equipementField.getText());
        }
        nbPiecesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(logement.getNbEquipements(), 100, nbPiecesSpinner.getValue()));
        pieceField.clear();
        equipementField.clear();
    }

    public void ajouterBien(ActionEvent actionEvent) {
        try {
            daoBien.create(getBien());
            daoLogement.create(logement);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        SceneManager.switchScene("Bien/ListeBien.fxml");
    }
}