package JDBC;

import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.pool.OracleDataSource;

public class CictOracleDataSource extends OracleDataSource {

    private static Connection connection = null;

    // Patron singleton
    private CictOracleDataSource(String userName, String mdp) throws SQLException {
        this.setURL("jdbc:oracle:thin:@telline.univ-tlse3.fr:1521:etupre");
        this.setUser(userName);
        this.setPassword(mdp);
        connection = this.getConnection();
    }

    public static void creerAcces(String userName, String mdp) throws SQLException {
        if (connection == null || connection.isClosed()) {
            new CictOracleDataSource(userName, mdp);
            System.out.println("Connexion réussie !");
        } else {
            System.out.println("Connexion déjà établie.");
        }
    }

    public static Connection getConnectionBD() {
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

    public static void main(String[] args) {
        try {
            // Créer un accès
            CictOracleDataSource.creerAcces("MCS4885A", "$iutinfo");

            // Utiliser la connexion
            Connection conn = CictOracleDataSource.getConnectionBD();
            if (conn != null && !conn.isClosed()) {
                System.out.println("Connexion active.");
            }

            // Fermer la connexion
            CictOracleDataSource.Deconnecter();
            System.out.println("Déconnexion réussie !");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
