package quizapp;

import org.junit.jupiter.api.Test;
import quizapp.list.CompetitorList;
import quizapp.model.Level;
import quizapp.model.Name;
import quizapp.model.QuizCompetitor;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CompetitorListTest {

    @Test
    void topPerformerIsCorrect() {
        QuizCompetitor c1 = new QuizCompetitor(1, new Name("A", null, "One"),
                Level.BEGINNER, 19, "CS", new int[]{1,0,1,0,1}); // 5.0
        QuizCompetitor c2 = new QuizCompetitor(2, new Name("B", null, "Two"),
                Level.ADVANCED, 20, "CS", new int[]{1,0,0,0,0}); // 1.0

        CompetitorList list = new CompetitorList();
        list.setAll(List.of(c1, c2));

        assertEquals(1, list.getTopPerformer().getCompetitorId());
    }

    @Test
    void frequencyCountsAllScores() {
        QuizCompetitor c1 = new QuizCompetitor(1, new Name("A", null, "One"),
                Level.BEGINNER, 19, "CS", new int[]{1,0,1,0,1});
        QuizCompetitor c2 = new QuizCompetitor(2, new Name("B", null, "Two"),
                Level.ADVANCED, 20, "CS", new int[]{0,0,0,0,0});

        CompetitorList list = new CompetitorList();
        list.setAll(List.of(c1, c2));

        Map<Integer,Integer> freq = list.getScoreFrequencies();
        // total scores = 10. c1 has three 1s, two 0s. c2 has five 0s.
        assertEquals(3, freq.get(1));
        assertEquals(7, freq.get(0));
    }
}