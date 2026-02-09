package quizapp.manager;

import quizapp.dao.CompetitorDAO;
import quizapp.list.CompetitorList;
import quizapp.model.QuizCompetitor;
import quizapp.model.QuizQuestion;
import quizapp.service.AuthService;
import quizapp.service.QuizService;

import java.util.List;

public class Manager {

    private final AuthService auth = new AuthService();

    private final CompetitorDAO competitorDAO = new CompetitorDAO();
    private final CompetitorList competitorList = new CompetitorList();

    private final QuizService quizService = new QuizService();

    // ---------- Auth ----------
    public void register(String username, String password) throws Exception {
        auth.register(username, password);
    }

    public boolean login(String username, String password) throws Exception {
        return auth.login(username, password);
    }

    // ---------- Competitors ----------
    public void addCompetitor(QuizCompetitor c) throws Exception {
        competitorDAO.insert(c);
    }

    public void loadCompetitors() throws Exception {
        competitorList.setAll(competitorDAO.findAll());
    }

    public CompetitorList getCompetitorList() {
        return competitorList;
    }

    public QuizCompetitor findCompetitorInDb(int competitorId) throws Exception {
        return competitorDAO.findById(competitorId);
    }

    public void updateCompetitorScores(int competitorId, int[] scores) throws Exception {
        competitorDAO.updateScores(competitorId, scores);
    }

    // ---------- Quiz ----------
    public List<QuizQuestion> getQuizQuestions(quizapp.model.Level level) {
        return quizService.getFiveQuestions(level);
    }
    public int scoreAnswer(int selectedIndex, int correctIndex) {
        return quizService.scoreAnswer(selectedIndex, correctIndex);
    }
    
    public void updateCompetitorDetails(QuizCompetitor c) throws Exception {
        competitorDAO.updateDetails(c);
    }

    public void deleteCompetitor(int competitorId) throws Exception {
        competitorDAO.delete(competitorId);
    }
}