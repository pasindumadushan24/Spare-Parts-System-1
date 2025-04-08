package lk.ijse.sparepartssystem.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {
    private static DBConnection dbConnection;
    private final Connection connection;


    private static final String URL = "jdbc:mysql://localhost:3306/parts?useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "549040@";


    private DBConnection() throws SQLException {
        connection = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static DBConnection getInstance() throws SQLException {
        return dbConnection == null ? dbConnection = new DBConnection() : dbConnection;
    }

    public Connection getConnection() {return connection;
    }
}



