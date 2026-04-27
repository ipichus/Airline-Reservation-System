package src;

import java.sql.*;

public class Delete {
    public void deletePassenger(String pName) {
        try {
            String url = "jdbc:mysql://127.0.0.1:3306/airline_db";
            String username = "root";
            String password = "1234";

            String query = "DELETE FROM passengers WHERE name = ?";

            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, pName);

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Deleted successfully");
            } else {
                System.out.println("Passenger not found");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Delete obj = new Delete();
        obj.deletePassenger("Rahul");
    }
}
