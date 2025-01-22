package utils;

import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.pool.OracleDataSource;

public class CictOracleDataSource extends OracleDataSource {

    private static Connection connection = null;

    private CictOracleDataSource(String userName, String mdp) throws SQLException {
        this.setURL("jdbc:oracle:thin:@telline.univ-tlse3.fr:1521:etupre");
        this.setUser(userName);
        this.setPassword(mdp);
        connection = this.getConnection();
    }

//    // Variante pour la connexion à la BD locale
//    private CictOracleDataSource(String userName, String mdp) throws SQLException {
//        this.setURL("jdbc:oracle:thin:@127.0.0.1:1521:orcl");
//        this.setUser(userName);
//        this.setPassword(mdp);
//        connection = this.getConnection();
//   }

    public static void creerAcces(String userName, String mdp) throws SQLException {
        if (connection == null || connection.isClosed()) {
            new CictOracleDataSource(userName, mdp);
            System.out.println("Connexion réussie !");
        } else {
            System.out.println("Connexion déjà établie.");
        }
    }

//    // Variante pour la connexion à la BD locale
//    public static Connection getConnectionBD() {
//        if (connection == null) {
//            try {
//                CictOracleDataSource.creerAcces("LHD5202A", "mdp123");
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
//        return connection;
//    }

    public static Connection getConnectionBD() {
        if (connection == null) {
            try {
                CictOracleDataSource.creerAcces("MCS4885A", "$iutinfo");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return connection;
    }

    public static void Deconnecter() throws SQLException {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Connection fermée.");
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                connection = null;
            }
        }
    }

//    public static void main(String[] args) {
//        try {
//            // Créer un accès
//            CictOracleDataSource.creerAcces("LHD5202A", "mdp123");
//
//            // Utiliser la connexion
//            Connection conn = CictOracleDataSource.getConnectionBD();
//            if (conn != null && !conn.isClosed()) {
//                System.out.println("Connexion active.");
//            }
//
//            // Fermer la connexion
//            CictOracleDataSource.Deconnecter();
//            System.out.println("Déconnexion réussie !");
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
}
