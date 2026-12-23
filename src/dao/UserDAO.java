package dao;
import java.awt.*;
import database.DBConnection;
import java.sql.*;

public class UserDAO {

    public String login(String username, String password) {

        String sql = "SELECT role FROM users WHERE username = ? AND password_hash = ? AND status = 'Active'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getString("role");
            }

        } catch (Exception e) {
            System.out.println("Login Error: " + e.getMessage());
        }

        return null;
    }
}