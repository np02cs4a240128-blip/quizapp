package quizapp.list;

import quizapp.model.QuizCompetitor;

import java.util.*;

/**
 * Stores and manages a collection of quiz competitors.
 * <p>
 * Responsibilities:
 * <ul>
 *   <li>Hold all competitors loaded from the database</li>
 *   <li>Find competitors by ID</li>
 *   <li>Compute the top performer (highest overall score)</li>
 *   <li>Compute summary statistics such as score frequencies</li>
 * </ul>
 * <p>
 * This class is used by the Manager and the UI reporting screens.
 */
public class CompetitorList {

    private final List<QuizCompetitor> competitors = new ArrayList<>();

    /**
     * Replaces the internal list of competitors with the provided list.
     *
     * @param list list of competitors (typically loaded from the database)
     */
    public void setAll(List<QuizCompetitor> list) {
        competitors.clear();
        competitors.addAll(list);
    }

    /**
     * Returns an unmodifiable view of all competitors currently stored.
     *
     * @return unmodifiable list of competitors
     */
    public List<QuizCompetitor> getAll() {
        return Collections.unmodifiableList(competitors);
    }

    /**
     * Returns the total number of competitors.
     *
     * @return total number of competitors
     */
    public int getTotalCompetitors() {
        return competitors.size();
    }

    /**
     * Finds a competitor by ID.
     *
     * @param competitorId competitor ID to search for
     * @return the matching competitor, or {@code null} if not found
     */
    public QuizCompetitor findById(int competitorId) {
        for (QuizCompetitor c : competitors) {
            if (c.getCompetitorId() == competitorId) return c;
        }
        return null;
    }

    /**
     * Returns the competitor with the highest overall score.
     *
     * @return top performer, or {@code null} if the list is empty
     */
    public QuizCompetitor getTopPerformer() {
        if (competitors.isEmpty()) return null;

        QuizCompetitor best = competitors.get(0);
        for (QuizCompetitor c : competitors) {
            if (c.getOverallScore() > best.getOverallScore()) best = c;
        }
        return best;
    }

    /**
     * Computes the frequency of individual question scores across ALL competitors.
     * <p>
     * Since each question is scored 0/1, the returned keys will be 0 and 1.
     *
     * @return a map where the key is the score value (0 or 1) and the value is the frequency
     */
    public Map<Integer, Integer> getScoreFrequencies() {
        Map<Integer, Integer> freq = new TreeMap<>();
        freq.put(0, 0);
        freq.put(1, 0);

        for (QuizCompetitor c : competitors) {
            for (int s : c.getScoreArray()) {
                freq.put(s, freq.getOrDefault(s, 0) + 1);
            }
        }
        return freq;
    }
}