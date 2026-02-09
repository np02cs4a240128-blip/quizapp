package quizapp.model;

public enum Level {
    BEGINNER(3),
    INTERMEDIATE(4),
    ADVANCED(5);

    private final int topN;

    Level(int topN) {
        this.topN = topN;
    }

    public int getTopN() {
        return topN;
    }
}