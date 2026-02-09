package quizapp.ui;

import quizapp.manager.Manager;
import quizapp.model.QuizCompetitor;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private final Manager manager;
    private final AppFrame frame;

    private final JLabel totalLabel = new JLabel("Total competitors: -");
    private final JLabel topLabel = new JLabel("Top performer: -");

    private final JTextField competitorIdField = new JTextField(10);

    private final JTextArea detailsArea = new JTextArea(14, 60);

    public DashboardPanel(Manager manager, AppFrame frame) {
        this.manager = manager;
        this.frame = frame;

        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JLabel title = new JLabel("Dashboard");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        add(title, BorderLayout.NORTH);

        // Left menu
        JPanel nav = new JPanel(new GridLayout(0, 1, 10, 10));
        nav.setBorder(BorderFactory.createTitledBorder("Menu"));

        JButton addCompetitorBtn = new JButton("Add Competitor");
        JButton reportBtn = new JButton("View Report");
        JButton logoutBtn = new JButton("Logout");

        nav.add(addCompetitorBtn);
        nav.add(reportBtn);
        nav.add(logoutBtn);

        add(nav, BorderLayout.WEST);

        // Center content
        JPanel center = new JPanel(new BorderLayout(10, 10));

        JPanel stats = new JPanel(new GridLayout(0, 1, 8, 8));
        stats.setBorder(BorderFactory.createTitledBorder("Quick Summary"));
        stats.add(totalLabel);
        stats.add(topLabel);
        center.add(stats, BorderLayout.NORTH);

        JPanel findPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        findPanel.setBorder(BorderFactory.createTitledBorder("Find Competitor"));

        JButton shortBtn = new JButton("Short Details");
        JButton fullBtn = new JButton("Full Details");
        JButton startQuizBtn = new JButton("Start Quiz");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");

        findPanel.add(new JLabel("Competitor ID:"));
        findPanel.add(competitorIdField);
        findPanel.add(shortBtn);
        findPanel.add(fullBtn);
        findPanel.add(startQuizBtn);
        findPanel.add(editBtn);
        findPanel.add(deleteBtn);

        center.add(findPanel, BorderLayout.CENTER);

        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        JScrollPane detailsScroll = new JScrollPane(detailsArea);
        detailsScroll.setBorder(BorderFactory.createTitledBorder("Competitor Full Details"));
        center.add(detailsScroll, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);

        // Actions
        addCompetitorBtn.addActionListener(e -> frame.showScreen(AppFrame.COMPETITOR_ADD));
        reportBtn.addActionListener(e -> frame.showReportScreen());
        logoutBtn.addActionListener(e -> frame.showScreen(AppFrame.LOGIN));

        shortBtn.addActionListener(e -> showShortDetails());
        fullBtn.addActionListener(e -> showFullDetails());
        startQuizBtn.addActionListener(e -> startQuiz());
        editBtn.addActionListener(e -> editCompetitor());
        deleteBtn.addActionListener(e -> deleteCompetitor());
    }

    public void refresh() {
        try {
            manager.loadCompetitors();
            int total = manager.getCompetitorList().getTotalCompetitors();
            totalLabel.setText("Total competitors: " + total);

            QuizCompetitor top = manager.getCompetitorList().getTopPerformer();
            if (top == null) topLabel.setText("Top performer: -");
            else topLabel.setText("Top performer: " + top.getCompetitorName().getFullName() +
                    " (" + String.format("%.1f", top.getOverallScore()) + ")");
        } catch (Exception ex) {
            totalLabel.setText("Total competitors: (DB error)");
            topLabel.setText("Top performer: (DB error)");
        }
    }

    private int readId() {
        return Integer.parseInt(competitorIdField.getText().trim());
    }

    private void showShortDetails() {
        try {
            int id = readId();
            QuizCompetitor c = manager.findCompetitorInDb(id);
            if (c == null) {
                detailsArea.setText("Invalid competitor ID.");
                return;
            }
            detailsArea.setText(c.getShortDetails());
        } catch (NumberFormatException ex) {
            detailsArea.setText("Enter a valid integer competitor ID.");
        } catch (Exception ex) {
            detailsArea.setText("DB Error: " + ex.getMessage());
        }
    }

    private void showFullDetails() {
        try {
            int id = readId();
            QuizCompetitor c = manager.findCompetitorInDb(id);
            if (c == null) {
                detailsArea.setText("Invalid competitor ID.");
                return;
            }
            detailsArea.setText(c.getFullDetails());
        } catch (NumberFormatException ex) {
            detailsArea.setText("Enter a valid integer competitor ID.");
        } catch (Exception ex) {
            detailsArea.setText("DB Error: " + ex.getMessage());
        }
    }

    private void startQuiz() {
        try {
            int id = readId();
            QuizCompetitor c = manager.findCompetitorInDb(id);
            if (c == null) {
                detailsArea.setText("Invalid competitor ID.");
                return;
            }
            frame.startQuizFor(id);
        } catch (NumberFormatException ex) {
            detailsArea.setText("Enter a valid integer competitor ID.");
        } catch (Exception ex) {
            detailsArea.setText("DB Error: " + ex.getMessage());
        }
    }

    private void editCompetitor() {
        try {
            int id = readId();
            QuizCompetitor c = manager.findCompetitorInDb(id);
            if (c == null) {
                detailsArea.setText("Invalid competitor ID.");
                return;
            }

            CompetitorEditDialog dialog = new CompetitorEditDialog(frame, manager, c, () -> {
                refresh();
                try {
                    QuizCompetitor updated = manager.findCompetitorInDb(id);
                    if (updated != null) detailsArea.setText(updated.getFullDetails());
                } catch (Exception ignored) {}
            });
            dialog.setVisible(true);

        } catch (NumberFormatException ex) {
            detailsArea.setText("Enter a valid integer competitor ID.");
        } catch (Exception ex) {
            detailsArea.setText("DB Error: " + ex.getMessage());
        }
    }

    private void deleteCompetitor() {
        try {
            int id = readId();
            QuizCompetitor c = manager.findCompetitorInDb(id);
            if (c == null) {
                detailsArea.setText("Invalid competitor ID.");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Delete competitor " + id + "?\nThis cannot be undone.",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                manager.deleteCompetitor(id);
                detailsArea.setText("Competitor " + id + " deleted.");
                refresh();
            }

        } catch (NumberFormatException ex) {
            detailsArea.setText("Enter a valid integer competitor ID.");
        } catch (Exception ex) {
            detailsArea.setText("DB Error: " + ex.getMessage());
        }
    }
}