package modele.dao;

import modele.dao.requetes.Requete;
import utils.CictOracleDataSource;

import java.sql.*;

public class DaoFonctionsSQL {

    public <T> Object callSQLFunction(Requete<T> req, T donnee) throws SQLException {

        Connection con = CictOracleDataSource.getConnectionBD();

        try (CallableStatement csSt = con.prepareCall(req.requete())) {
            req.parametres(csSt, donnee);
            csSt.execute();

            Object res =  csSt.getObject(1);
            csSt.close();

            return res;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public <T> Object callSQLFunction(Requete<T> req, T donnee, String... params) throws SQLException {

        Connection con = CictOracleDataSource.getConnectionBD();

        try (CallableStatement csSt = con.prepareCall(req.requete())) {
            req.parametres(csSt, donnee, params);
            csSt.execute();

            Object res =  csSt.getObject(1);
            csSt.close();

            return res;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public <T> void callSQLProcedure(Requete<T> req, T donnee) throws SQLException {

        Connection con = CictOracleDataSource.getConnectionBD();

        try (CallableStatement csSt = con.prepareCall(req.requete())) {
            req.parametres(csSt, donnee);
            csSt.execute();

        } catch (SQLException e) {
            e.printStackTrace();

        }
    }
}
