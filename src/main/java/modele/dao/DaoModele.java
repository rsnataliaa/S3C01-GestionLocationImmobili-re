package modele.dao;

import modele.dao.requetes.Requete;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import utils.CictOracleDataSource;

public abstract class DaoModele<T> implements Dao<T> {

    protected abstract T creerInstance(ResultSet curseur) throws SQLException;

    protected List<T> select(PreparedStatement prSt) throws SQLException {
        List<T> res = new ArrayList<T>();
        try {
            ResultSet rs = prSt.executeQuery();
            while (rs.next()) {
                res.add(creerInstance(rs));
            }
            rs.close();
        } finally {
            prSt.close();
        }
        return res;
    }

    public int miseAJour(Requete<T> req, T donnee) throws SQLException {
        Connection con = CictOracleDataSource.getConnectionBD();
        PreparedStatement prSt = null;
        try {
            prSt = con.prepareStatement(req.requete());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.parametres(prSt, donnee);
        int res = prSt.executeUpdate();
        prSt.close();
        return res;
    }

    public List<T> find(Requete<T> req, String... id) throws SQLException {
        Connection con = CictOracleDataSource.getConnectionBD();
        PreparedStatement prSt = null;
        try {
            prSt = con.prepareStatement(req.requete());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.parametres(prSt, id);
        List<T> res = select(prSt);
        prSt.close();
        return res;
    }

    public T findById(Requete<T> req, String... id) throws SQLException {
        List<T> res = find(req, id);

        if (!res.isEmpty()) {
            return res.get(0);
        }
        return null;
    }
}