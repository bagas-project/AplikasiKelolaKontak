import java.sql.*;

public class DatabaseHelper {
    private static final String URL = "jdbc:sqlite:src/database/kontak.db";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}
