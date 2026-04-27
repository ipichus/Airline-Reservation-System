package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Create {
    public void create() {
        try {
            String url = "jdbc:mysql://127.0.0.1:3306/airline_db";
            String username = "root";
            String password = "1234";
            
            Connection con = DriverManager.getConnection(url, username, password);

            String flightQuery = "INSERT INTO flights VALUES(?,?,?,?)";
            PreparedStatement pst1 = con.prepareStatement(flightQuery);
            pst1.setInt(1, 101);
            pst1.setString(2, "Chennai");
            pst1.setString(3, "Mumbai");
            pst1.setInt(4, 150);
            pst1.executeUpdate();

            String passengerQuery = "INSERT INTO passengers VALUES(?,?)";
            PreparedStatement pst2 = con.prepareStatement(passengerQuery);
            pst2.setInt(1, 501);
            pst2.setString(2, "Rahul");
            pst2.executeUpdate();

            con.close();
            System.out.println("Data created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Create obj = new Create();
        obj.create();
    }
}


