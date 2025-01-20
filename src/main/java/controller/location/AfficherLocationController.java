package controller.location;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import modele.Bail;
import modele.Bien;
import modele.Location;
import modele.dao.DaoBail;
import modele.dao.DaoBien;
import modele.dao.DaoLocation;
import modele.dao.requetes.RequeteSelectBailById;
import modele.dao.requetes.RequeteSelectLocationById;
import org.controlsfx.control.ToggleSwitch;
import utils.SceneManager;

import java.sql.Date;
import java.sql.SQLException;

public class AfficherLocationController {

    private Location location;
    private DaoLocation daoLocation;

    @FXML
    private TextField IDContrat;
    @FXML
    private ToggleSwitch paiementAJour;
    @FXML
    private DatePicker DateSignatureBail;
    @FXML
    private DatePicker DateFinBail;
    @FXML
    private TextField LoyerTTC;
    @FXML
    private TextField IndiceInitial;
    @FXML
    private TextField Caution;
    @FXML
    private TextField ValeurProvisionInitiale;

    /*
    Manque le statut,... (les selects comboBox)
     */

    public void setLocation(Location location) {
        this.location = location;
        initializeFields();
    }

    @FXML
    private void initialize() {
        daoLocation = new DaoLocation();
    }

    private void initializeFields() {
        if (location != null) {
            IDContrat.setText(location.getIDContrat());
            paiementAJour.setSelected(location.getBailActifON());
            DateSignatureBail.setValue(Date.valueOf(location.getDateSignatureBail()).toLocalDate());
            DateFinBail.setValue(Date.valueOf(location.getDateFinBail()).toLocalDate());
            LoyerTTC.setText(String.valueOf(location.getLoyerTTC()));
            IndiceInitial.setText(String.valueOf(location.getIndiceInitial()));
            Caution.setText(String.valueOf(location.getCaution()));
            ValeurProvisionInitiale.setText(String.valueOf(location.getValeurProvisionInitiale()));
        }
    }

    @FXML
    public void updateLocation() {
        String idContrat = IDContrat.getText();
        Float loyer = LoyerTTC.getText() == null ? 0 : Float.parseFloat(LoyerTTC.getText());
        Float caution = Caution.getText() == null ? 0 : Float.parseFloat(Caution.getText());
        int indiceInitial = IndiceInitial.getText() == null ? 0 : Integer.parseInt(IndiceInitial.getText());
        String dateSignatureBail = DateSignatureBail.getValue().toString();
        Float valeurProvInit = ValeurProvisionInitiale.getText() == null ? 0 : Float.parseFloat(ValeurProvisionInitiale.getText());
        Bien bien = null;
        try {
            bien = new DaoBail().findById(new RequeteSelectBailById(), idContrat).getBien();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        Bail bail = new Bail(idContrat, loyer, caution, indiceInitial, dateSignatureBail, valeurProvInit, bien);

        try {
            Location location = new Location(bail, DateFinBail.getValue().toString(), daoLocation.findById(new RequeteSelectLocationById(), idContrat).getDateDernierLoyer(),
                    daoLocation.findById(new RequeteSelectLocationById(), idContrat).getPaiementAEffectuer(),
                    daoLocation.findById(new RequeteSelectLocationById(), idContrat).getLocataire());
            location.setPaiementAJour(paiementAJour.isSelected());
            daoLocation.update(location);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void afficherBien() {
        SceneManager.switchScene("Bien/Bien.fxml");
    }

    @FXML
    public void afficherLocataire() {
        SceneManager.switchScene("Locataire/Locataire.fxml");
    }

    @FXML
    public void afficherChargeLocation() {
        SceneManager.switchScene("ChargeLocation/ChargeLocation.fxml");
    }

    @FXML
    public void afficherDocuments() {
        SceneManager.switchScene("Documents/Documents.fxml");
    }
}
