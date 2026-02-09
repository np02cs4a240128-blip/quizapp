package quizapp.model;

import java.util.Arrays;

public class QuizCompetitor {
    private int competitorId;
    private Name competitorName;
    private Level level;

    // extra attributes (you chose 2)
    private int age;
    private String course;

    // Part Two: array of 5 integer scores (0/1)
    private int[] scores;

    public QuizCompetitor(int competitorId, Name competitorName, Level level, int age, String course, int[] scores) {
        this.competitorId = competitorId;
        this.competitorName = competitorName;
        this.level = level;
        this.age = age;
        this.course = course;
        this.scores = scores;
    }

    public int getCompetitorId() { return competitorId; }
    public void setCompetitorId(int competitorId) { this.competitorId = competitorId; }

    public Name getCompetitorName() { return competitorName; }
    public void setCompetitorName(Name competitorName) { this.competitorName = competitorName; }

    public Level getLevel() { return level; }
    public void setLevel(Level level) { this.level = level; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    // required by brief
    public int[] getScoreArray() { return scores; }
    public void setScores(int[] scores) { this.scores = scores; }

    // required by brief (updated for Part Two)
    public double getOverallScore() {
        // scores are 0/1. We compute average of top N, then scale to 0..5 for a nice "overall score".
        if (scores == null || scores.length == 0) return 0;

        int n = level.getTopN();
        int[] copy = Arrays.copyOf(scores, scores.length);
        Arrays.sort(copy); // ascending

        // take top N from the end
        int count = Math.min(n, copy.length);
        int sum = 0;
        for (int i = copy.length - count; i < copy.length; i++) sum += copy[i];

        double avgTopN = (double) sum / count; // 0..1
        return avgTopN * 5.0; // scale to 0..5
    }

    // required by brief
    public String getFullDetails() {
        return "Competitor number " + competitorId + ", name " + competitorName.getFullName() +
                ", age " + age + ", course " + course + ".\n" +
                competitorName.getFirstName() + " is " + level +
                " and received these scores: " + Arrays.toString(scores) + ".\n" +
                "This gives an overall score of " + String.format("%.1f", getOverallScore()) + ".";
    }

    // required by brief (format must match)
    public String getShortDetails() {
        return "CN " + competitorId + " (" + competitorName.getInitials() + ") has overall score " +
                String.format("%.1f", getOverallScore()) + ".";
    }

    public String scoresAsString() {
        if (scores == null) return "";
        StringBuilder sb = new StringBuilder();
        for (int s : scores) sb.append(s).append(" ");
        return sb.toString().trim();
    }
}