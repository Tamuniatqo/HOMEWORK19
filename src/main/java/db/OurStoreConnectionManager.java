package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

    public class OurStoreConnectionManager {
        private static final String DB_URL =
                "jdbc:sqlserver://localhost:1433;databaseName=OurStore;integratedSecurity=true;encrypt=false;trustServerCertificate=true";

        public static Connection getConnection() throws SQLException {
            return DriverManager.getConnection(DB_URL);
        }

        public static void closeConnection(Connection conn) {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        public static void testConnection() {
            try (Connection conn = getConnection()) {
                if (conn != null) System.out.println("Connected successfully!");
                else System.out.println("Connection failed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        }
    }