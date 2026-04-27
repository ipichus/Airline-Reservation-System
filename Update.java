package src;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Update {
    public void update() {
        try {
            String url = "jdbc:mysql://127.0.0.1:3306/airline_db";
            String username = "root";
            String password = "1234";

            String query = "UPDATE flights SET dest = ? WHERE f_id = ?";

            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, "Dubai");
            pst.setInt(2, 101);

            pst.executeUpdate();
            con.close();
            System.out.println("Flight destination updated successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Update obj = new Update();
        obj.update();
    }
}
