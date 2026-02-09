package quizapp.service;

import quizapp.dao.UserDAO;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class AuthService {
    private final UserDAO dao = new UserDAO();

    public void register(String username, String password) throws Exception {
        if (username == null || username.isBlank()) throw new IllegalArgumentException("Username required.");
        if (password == null || password.length() < 4) throw new IllegalArgumentException("Password must be 4+ characters.");
        if (dao.usernameExists(username)) throw new IllegalArgumentException("Username already exists.");
        dao.insertUser(username, hash(password));
    }

    public boolean login(String username, String password) throws Exception {
        if (username == null || username.isBlank() || password == null) return false;
        return dao.validLogin(username, hash(password));
    }

    private String hash(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] out = md.digest(input.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b : out) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}