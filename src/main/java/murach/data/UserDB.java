package murach.data;

import java.sql.*;
import java.util.ArrayList;
import murach.business.User;

public class UserDB {
   private static Connection getConnection() throws SQLException {
    String url  = "jdbc:mysql://mysql-15cb0e9b-tnumber696-ebdf.e.aivencloud.com:16607/defaultdb?useSSL=true&requireSSL=true&serverTimezone=UTC";
    String user = "avnadmin";
    String pass = "AVNS_Fwodpkd9L5BNvjfqHMH";

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (ClassNotFoundException e) {
        e.printStackTrace();
    }
    return DriverManager.getConnection(url, user, pass);
}


    public static ArrayList<User> selectUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM users");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User u = new User();
                u.setEmail(rs.getString("Email"));
                u.setFirstName(rs.getString("FirstName"));
                u.setLastName(rs.getString("LastName"));
                users.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static User selectUser(String email) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM users WHERE Email=?")) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setEmail(rs.getString("Email"));
                u.setFirstName(rs.getString("FirstName"));
                u.setLastName(rs.getString("LastName"));
                return u;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static int insert(User u) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO users VALUES (?,?,?)")) {
            ps.setString(1, u.getEmail());
            ps.setString(2, u.getFirstName());
            ps.setString(3, u.getLastName());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int update(User u) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE users SET FirstName=?, LastName=? WHERE Email=?")) {
            ps.setString(1, u.getFirstName());
            ps.setString(2, u.getLastName());
            ps.setString(3, u.getEmail());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int delete(User u) {
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM users WHERE Email=?")) {
            ps.setString(1, u.getEmail());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
