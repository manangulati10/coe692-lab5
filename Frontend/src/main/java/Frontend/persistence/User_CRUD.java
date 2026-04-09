package Frontend.persistence;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class User_CRUD {

    public static String[] authenticate(String userId, String password) {

        try {
            Connection con = DBConnection.getCon();

            String sql = "SELECT userId, password, role FROM Users WHERE userId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbPass = rs.getString("password");
                String role = rs.getString("role");

                if (dbPass != null && dbPass.equals(password)) {
                    return new String[]{userId, role};
                }
            }

            con.close();

        } catch (Exception e) {
            System.out.println("User_CRUD error: " + e);
        }

        return null;
    }
}