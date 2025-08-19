import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HospitalService {
    public void addPatient(Patient p) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO patients VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, p.getId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getDisease());
            ps.executeUpdate();
            System.out.println("Patient added.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showAllPatients() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM patients";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " - " +
                    rs.getString(2) + " - " +
                    rs.getString(3));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
