package ParcelBackend.persistence;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getCon() throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        String dbUrl = System.getenv("DB_URL");
        return DriverManager.getConnection(
            "jdbc:mysql://" + dbUrl + "/lab3db?allowPublicKeyRetrieval=true&useSSL=false",
            "root",
            "student"
        );
    }
}