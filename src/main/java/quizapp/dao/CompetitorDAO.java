package quizapp.dao;

import quizapp.model.Level;
import quizapp.model.Name;
import quizapp.model.QuizCompetitor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompetitorDAO {

    public void insert(QuizCompetitor c) throws Exception {
        String sql = """
                INSERT INTO Competitors
                (competitorId, firstName, middleName, lastName, level, age, course, score1, score2, score3, score4, score5)
                VALUES (?,?,?,?,?,?,?,?,?,?,?,?)
                """;

        int[] s = c.getScoreArray();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, c.getCompetitorId());
            ps.setString(2, c.getCompetitorName().getFirstName());
            ps.setString(3, c.getCompetitorName().getMiddleName());
            ps.setString(4, c.getCompetitorName().getLastName());
            ps.setString(5, c.getLevel().name());
            ps.setInt(6, c.getAge());
            ps.setString(7, c.getCourse());

            ps.setInt(8, s[0]);
            ps.setInt(9, s[1]);
            ps.setInt(10, s[2]);
            ps.setInt(11, s[3]);
            ps.setInt(12, s[4]);

            ps.executeUpdate();
        }
    }

    public void updateScores(int competitorId, int[] scores) throws Exception {
        String sql = """
                UPDATE Competitors
                SET score1=?, score2=?, score3=?, score4=?, score5=?
                WHERE competitorId=?
                """;
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, scores[0]);
            ps.setInt(2, scores[1]);
            ps.setInt(3, scores[2]);
            ps.setInt(4, scores[3]);
            ps.setInt(5, scores[4]);
            ps.setInt(6, competitorId);
            ps.executeUpdate();
        }
    }

    public void updateDetails(QuizCompetitor c) throws Exception {
        String sql = """
                UPDATE Competitors
                SET firstName=?, middleName=?, lastName=?, level=?, age=?, course=?
                WHERE competitorId=?
                """;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getCompetitorName().getFirstName());
            ps.setString(2, c.getCompetitorName().getMiddleName());
            ps.setString(3, c.getCompetitorName().getLastName());
            ps.setString(4, c.getLevel().name());
            ps.setInt(5, c.getAge());
            ps.setString(6, c.getCourse());
            ps.setInt(7, c.getCompetitorId());

            ps.executeUpdate();
        }
    }
    
    public void delete(int competitorId) throws Exception {
        String sql = "DELETE FROM Competitors WHERE competitorId=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, competitorId);
            ps.executeUpdate();
        }
    }

    public QuizCompetitor findById(int competitorId) throws Exception {
        String sql = "SELECT * FROM Competitors WHERE competitorId=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, competitorId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return mapRow(rs);
            }
        }
    }

    public List<QuizCompetitor> findAll() throws Exception {
        String sql = "SELECT * FROM Competitors ORDER BY competitorId";
        List<QuizCompetitor> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private QuizCompetitor mapRow(ResultSet rs) throws Exception {
        int id = rs.getInt("competitorId");
        String first = rs.getString("firstName");
        String middle = rs.getString("middleName");
        String last = rs.getString("lastName");
        Level level = Level.valueOf(rs.getString("level"));

        int age = rs.getInt("age");
        String course = rs.getString("course");

        int[] scores = new int[] {
                rs.getInt("score1"),
                rs.getInt("score2"),
                rs.getInt("score3"),
                rs.getInt("score4"),
                rs.getInt("score5")
        };

        return new QuizCompetitor(id, new Name(first, middle, last), level, age, course, scores);
    }
}