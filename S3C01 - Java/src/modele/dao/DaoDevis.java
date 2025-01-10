package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoDevis extends DaoModele<Devis> implements Dao<Devis> {

    @Override
    public List<Devis> findAll() throws SQLException {
        return find(new RequeteSelectDevis());
    }

    @Override
    public void update(Devis obj) throws SQLException {
        Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), obj.getNumDevis());
        if (devis != null) {
            try {
                miseAJour(new RequeteUpdateDevis(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le devis ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Devis obj) throws SQLException {
        Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), obj.getNumDevis());
        if (devis == null) {
            try {
                miseAJour(new RequeteCreateDevis(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le devis existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Devis obj) throws SQLException {
        Devis devis = new DaoDevis().findById(new RequeteSelectDevisById(), obj.getNumDevis());
        if (devis != null) {
            try {
                miseAJour(new RequeteDeleteDevisById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le devis ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Devis creerInstance(ResultSet curseur) throws SQLException {
        try {
            String NumDevis = curseur.getString("NumDevis");
            String Entreprise = curseur.getString("Entreprise");
            float Montant = curseur.getFloat("Montant");
            String DateDevis = curseur.getDate("DateDevis").toString();
            String DescriptionTravaux = curseur.getString("DescriptionTravaux");

            return new Devis(NumDevis, Entreprise, Montant, DateDevis, DescriptionTravaux);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
