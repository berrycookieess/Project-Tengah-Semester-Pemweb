import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class App {
    public static void main(String[] args) {
        // ganti port dan password sesuai konfigurasi mariadb masing-masing
        // gunakan database akademik
        String url = "jdbc:mariadb://localhost:3306/akademik";
        String username = "root";
        String password = "Devitaadhani3012";

            try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Koneksi Berhasil!");

            Statement stmt = conn.createStatement();
            String query = "SELECT * FROM mahasiswa";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                System.out.println("Result: ");
                System.out.println("NIM: " + rs.getString("NIM"));
                System.out.println("ID_Seleksi_Masuk: " + rs.getInt("ID_Seleksi_Masuk"));
                System.out.println("ID_Program_Studi: " + rs.getInt("ID_Program_Studi"));
                System.out.println("Nama: " + rs.getString("nama"));
                System.out.println("Angkatan: " + rs.getInt("angkatan"));
                System.out.println("Tanggal Lahir: " + rs.getDate("tgl_lahir"));
                System.out.println("Kota Lahir: " + rs.getString("kota_lahir"));
                System.out.println("IPK:" + rs.getDouble("ipk"));
                System.out.println("Jenis Kelamin: " + rs.getString("jenis_kelamin"));
                
                System.out.println("--------------------------------------------------------");
    }
        // UPDATE John Doe
        /*String query2 =
            "update mahasiswa " +
            "set NIM = '230441100001' " +
            "where nama = 'John Doe'";

        stmt.executeUpdate(query2);

        System.out.println("Data John Doe berhasil diupdate");*/

        //INSERT ke dalam tabel PROGRAM_STUDI
        String query3 =
            "insert into program_studi " +
            "(ID_Program_Studi, ID_Strata, ID_Jurusan, Program_Studi) " +
            "values (220, 2, 22, 'Cyber Security')";

        int hasil = stmt.executeUpdate(query3);

        System.out.println("Jumlah data ditambah: " + hasil);

                /*String query2 = "INSERT INTO mahasiswa (NIM, ID_Seleksi_Masuk, ID_Program_Studi, nama, angkatan, tgl_lahir, kota_lahir, jenis_kelamin) " + "VALUES ('123456789', 1, 211, 'John Doe', 2023, '2000-01-01', 'Jakarta', 'P')";
            stmt.executeUpdate(query2);*/

            } catch (SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
            }
    }
}