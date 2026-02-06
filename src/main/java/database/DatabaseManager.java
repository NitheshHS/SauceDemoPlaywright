package database;

import java.sql.*;

public class DatabaseManager {
    Connection conn=null;

    public DatabaseManager(String url,String username, String password) throws SQLException {
        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            this.conn = connection;
            System.out.println("Connected to database successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet executeQuery(String query) throws SQLException {
        Statement statement = conn.createStatement();
        ResultSet resultSet = statement.executeQuery(query);
        return resultSet;
    }
}
