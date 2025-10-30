import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateDatabase {
        public static void main(String[] args) {
        // Lokasi file database
        String url = "jdbc:sqlite:src/database/kontak.db";

        // SQL untuk membuat tabel
        String sql = "CREATE TABLE IF NOT EXISTS kontak ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                   + "nama TEXT NOT NULL, "
                   + "telepon TEXT NOT NULL, "
                   + "kategori TEXT NOT NULL"
                   + ");";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);
            System.out.println("Database dan tabel 'kontak' berhasil dibuat di: " + url);

        } catch (SQLException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}