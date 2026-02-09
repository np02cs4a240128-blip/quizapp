package quizapp.ui;

import quizapp.manager.Manager;

import javax.swing.*;
import java.awt.*;

public class AppFrame extends JFrame {

    public static final String LOGIN = "LOGIN";
    public static final String REGISTER = "REGISTER";
    public static final String DASHBOARD = "DASHBOARD";
    public static final String COMPETITOR_ADD = "COMPETITOR_ADD";
    public static final String QUIZ = "QUIZ";
    public static final String REPORT = "REPORT";

    private final CardLayout layout = new CardLayout();
    private final JPanel cards = new JPanel(layout);

    private final Manager manager = new Manager();

    private final DashboardPanel dashboardPanel;
    private final CompetitorAddPanel competitorAddPanel;
    private final QuizPanel quizPanel;
    private final ReportPanel reportPanel;

    public AppFrame() {
        setTitle("Quiz App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        dashboardPanel = new DashboardPanel(manager, this);
        competitorAddPanel = new CompetitorAddPanel(manager, this);
        quizPanel = new QuizPanel(manager, this);
        reportPanel = new ReportPanel(manager, this);

        cards.add(new LoginPanel(manager, this), LOGIN);
        cards.add(new RegisterPanel(manager, this), REGISTER);
        cards.add(dashboardPanel, DASHBOARD);
        cards.add(competitorAddPanel, COMPETITOR_ADD);
        cards.add(quizPanel, QUIZ);
        cards.add(reportPanel, REPORT);

        setContentPane(cards);
        showScreen(LOGIN);
    }

    public void showScreen(String name) {
        if (DASHBOARD.equals(name)) {
            dashboardPanel.refresh();
        } else if (REPORT.equals(name)) {
            reportPanel.refresh();
        }
        layout.show(cards, name);
    }

    public void showDashboard() {
        dashboardPanel.refresh();
        showScreen(DASHBOARD);
    }

    public void showReportScreen() {
        reportPanel.refresh();
        showScreen(REPORT);
    }

    public void startQuizFor(int competitorId) {
        quizPanel.startForCompetitor(competitorId);
        showScreen(QUIZ);
    }
}