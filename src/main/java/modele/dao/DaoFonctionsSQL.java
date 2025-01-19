package modele.dao;

import modele.dao.requetes.Requete;
import utils.CictOracleDataSource;

import java.sql.*;

public class DaoFonctionsSQL {

    public Object callSQLFunction(Requete<Object> req, Object donnee) throws SQLException {

        Connection con = CictOracleDataSource.getConnectionBD();
        CallableStatement csSt = null;

        try {
            csSt = con.prepareCall(req.requete());
            req.parametres(csSt, donnee);

            csSt.execute();
            return csSt.getObject(1);

        } catch (SQLException e) {
            e.printStackTrace();

        } finally {
            if (csSt != null) {
                csSt.close();
            }
        }
        return null;
    }
}
