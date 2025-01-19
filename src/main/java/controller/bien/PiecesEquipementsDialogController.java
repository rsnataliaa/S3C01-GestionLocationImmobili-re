package controller.bien;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import modele.PieceEquipement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PiecesEquipementsDialogController {

    @FXML
    private TextField pieceField;

    @FXML
    private TextField equipementField;

    @FXML
    private TableView<PieceEquipement> equipementsTable;

    // Stocker les équipements dans une Map
    private final Map<String, List<String>> piecesEquipementsMap = new HashMap<>();

    // Liste observable pour afficher dans le tableau
    private final ObservableList<PieceEquipement> equipementsList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configurer les colonnes du tableau
        equipementsTable.setItems(equipementsList);
    }

    @FXML
    public void ajouterEquipement() {
        String piece = pieceField.getText().trim();
        String equipement = equipementField.getText().trim();

        // Vérifier que les champs ne sont pas vides
        if (piece.isEmpty() || equipement.isEmpty()) {
            System.err.println("Les champs 'Pièce' et 'Équipement' doivent être remplis.");
            return;
        }

        // Ajouter l'équipement à la Map
        piecesEquipementsMap.putIfAbsent(piece, new ArrayList<>());
        piecesEquipementsMap.get(piece).add(equipement);

        // Ajouter à la liste observable pour affichage
        equipementsList.add(new PieceEquipement(piece, equipement));

        // Réinitialiser les champs de saisie
        pieceField.clear();
        equipementField.clear();
    }

    @FXML
    public void supprimerEquipement() {
        // Obtenir l'élément sélectionné
        PieceEquipement selectedItem = equipementsTable.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            // Supprimer de la liste observable
            equipementsList.remove(selectedItem);

            // Supprimer de la Map
            List<String> equipements = piecesEquipementsMap.get(selectedItem.getPiece());
            if (equipements != null) {
                equipements.remove(selectedItem.getEquipement());
                if (equipements.isEmpty()) {
                    piecesEquipementsMap.remove(selectedItem.getPiece());
                }
            }
        } else {
            System.err.println("Aucun équipement sélectionné pour suppression.");
        }
    }

    public Map<String, List<String>> getPiecesEquipementsMap() {
        return piecesEquipementsMap;
    }
}
