package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import modele.*;
import modele.dao.requetes.*;

public class DaoBatiment extends DaoModele<Batiment> implements Dao<Batiment> {

    @Override
    public List<Batiment> findAll() throws SQLException {
        return find(new RequeteSelectBatiment());
    }

    @Override
    public void update(Batiment obj) throws SQLException {
        Batiment batiment = new DaoBatiment().findById(new RequeteSelectBatimentById(), obj.getIDBatiment());
        if (batiment != null) {
            try {
                miseAJour(new RequeteUpdateBatiment(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalStateException("Le bâtiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    public void create(Batiment obj) throws SQLException {
        Batiment batiment = new DaoBatiment().findById(new RequeteSelectBatimentById(), obj.getIDBatiment());
        System.out.println("ici1");
        if (batiment == null) {
            try {
                System.out.println("ici2");
                System.out.println(miseAJour(new RequeteCreateBatiment(), obj));
                System.out.println("ici3");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Insertion existante pour le bâtiment : " + obj.getIDBatiment());
            throw new IllegalArgumentException("Le bâtiment existe déjà dans la BD");
        }
    }

    @Override
    public void delete(Batiment obj) throws SQLException {
        Batiment batiment = new DaoBatiment().findById(new RequeteSelectBatimentById(), obj.getIDBatiment());
        if (batiment != null) {
            try {
                miseAJour(new RequeteDeleteBatimentById(), obj);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            throw new IllegalArgumentException("Le bâtiment ne doit pas être vide et doit exister dans la BD");
        }
    }

    @Override
    protected Batiment creerInstance(ResultSet curseur) throws SQLException {
        try {
            String ID = curseur.getString("IDBatiment");
            String Adresse = curseur.getString("Adresse");
            String CodePostal = curseur.getString("CP");
            String Ville = curseur.getString("Ville");
            String Date = String.valueOf(curseur.getDate("DateConstruction"));
            Batiment bat = new Batiment(ID, Adresse, CodePostal, Ville, Date);
            bat.setBatActifON(curseur.getString("BatActifON").equals("O"));
            return bat;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
