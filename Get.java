package src;
import java.sql.*;

public class Get {
    public void getByDest(String cityName) {
        try {
            String url = "jdbc:mysql://127.0.0.1:3306/airline_db";
            String username = "root";
            String password = "1234";
            
            String query = "SELECT * FROM flights WHERE dest = ?";
            
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement pst = con.prepareStatement(query);
            
            pst.setString(1, cityName);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("Flight ID: " + rs.getInt(1));
                System.out.println("Source: " + rs.getString(2));
                System.out.println("Destination: " + rs.getString(3));
                System.out.println("Available Seats: " + rs.getInt(4));
            } else {
                System.out.println("Flight not found");
            }
            
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Get obj = new Get();
        obj.getByDest("Mumbai");
    }
}
