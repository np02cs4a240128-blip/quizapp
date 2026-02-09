package quizapp.dao;

import java.sql.*;

public class UserDAO {

    public boolean usernameExists(String username) throws Exception {
        String sql = "SELECT 1 FROM Users WHERE username=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public void insertUser(String username, String passwordHash) throws Exception {
        String sql = "INSERT INTO Users(username,passwordHash) VALUES(?,?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.executeUpdate();
        }
    }

    public boolean validLogin(String username, String passwordHash) throws Exception {
        String sql = "SELECT 1 FROM Users WHERE username=? AND passwordHash=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }
}