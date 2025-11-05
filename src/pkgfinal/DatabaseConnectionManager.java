package pkgfinal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnectionManager {

    private static final String URL = "jdbc:mysql://localhost:3306/schooladmin";
    private static final String USER = "root";
    private static final String PASSWORD = "mysql";

    private static DatabaseConnectionManager instance;

    private DatabaseConnectionManager() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new IllegalStateException("Driver JDBC não encontrado", ex);
        }
    }

    public static synchronized DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
