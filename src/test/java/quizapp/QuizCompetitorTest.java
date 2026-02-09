package quizapp;

import org.junit.jupiter.api.Test;
import quizapp.model.Level;
import quizapp.model.Name;
import quizapp.model.QuizCompetitor;

import static org.junit.jupiter.api.Assertions.*;

public class QuizCompetitorTest {

    @Test
    void overallScoreBeginnerTop3() {
        // scores: 1,0,1,0,1 => top3 = 1,1,1 => avg=1 => overall=5
        QuizCompetitor c = new QuizCompetitor(1, new Name("A", null, "B"),
                Level.BEGINNER, 20, "CS", new int[]{1,0,1,0,1});
        assertEquals(5.0, c.getOverallScore(), 0.0001);
    }

    @Test
    void overallScoreIntermediateTop4() {
        // top4 = 1,1,1,0 => avg=0.75 => overall=3.75
        QuizCompetitor c = new QuizCompetitor(1, new Name("A", null, "B"),
                Level.INTERMEDIATE, 20, "CS", new int[]{1,0,1,0,1});
        assertEquals(3.75, c.getOverallScore(), 0.0001);
    }

    @Test
    void overallScoreAdvancedTop5() {
        // avg = 3/5 = 0.6 => overall=3.0
        QuizCompetitor c = new QuizCompetitor(1, new Name("A", null, "B"),
                Level.ADVANCED, 20, "CS", new int[]{1,0,1,0,1});
        assertEquals(3.0, c.getOverallScore(), 0.0001);
    }
}