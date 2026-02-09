package quizapp.ui;

import quizapp.manager.Manager;
import quizapp.model.QuizCompetitor;
import quizapp.model.QuizQuestion;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuizPanel extends JPanel {

    private final Manager manager;
    private final AppFrame frame;

    private int competitorId;
    private QuizCompetitor competitor;

    private List<QuizQuestion> questions;
    private int index;

    private final int[] selectedOption = new int[5];
    private final int[] scores = new int[5];

    private final JLabel headerLabel = new JLabel("Quiz", SwingConstants.CENTER);
    private final JLabel progressLabel = new JLabel("Question 1 of 5", SwingConstants.CENTER);
    private final JLabel questionLabel = new JLabel("Question text");

    private final JRadioButton[] optionButtons = new JRadioButton[4];
    private final ButtonGroup group = new ButtonGroup();

    private final JButton nextBtn = new JButton("Next");
    private final JButton finishBtn = new JButton("Finish");
    private final JButton backBtn = new JButton("Back");

    public QuizPanel(Manager manager, AppFrame frame) {
        this.manager = manager;
        this.frame = frame;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        JPanel top = new JPanel(new GridLayout(0,1));
        headerLabel.setFont(headerLabel.getFont().deriveFont(18f));
        progressLabel.setFont(progressLabel.getFont().deriveFont(Font.PLAIN, 14f));
        top.add(headerLabel);
        top.add(progressLabel);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        questionLabel.setFont(questionLabel.getFont().deriveFont(16f));
        center.add(questionLabel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel(new GridLayout(0, 1, 6, 6));
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i] = new JRadioButton("Option " + (i + 1));
            final int idx = i;
            optionButtons[i].addActionListener(e -> {
                selectedOption[index] = idx;
                updateButtonsEnabled();
            });
            group.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        center.add(optionsPanel, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        bottom.add(backBtn);
        bottom.add(nextBtn);
        bottom.add(finishBtn);
        add(bottom, BorderLayout.SOUTH);

        backBtn.addActionListener(e -> frame.showDashboard());

        nextBtn.addActionListener(e -> {
            index++;
            showQuestion(index);
        });

        finishBtn.addActionListener(e -> finishQuiz());
    }

    public void startForCompetitor(int competitorId) {
        this.competitorId = competitorId;

        for (int i = 0; i < 5; i++) {
            selectedOption[i] = -1;
            scores[i] = 0;
        }

        index = 0;
        group.clearSelection();

        try {
            competitor = manager.findCompetitorInDb(competitorId);
            if (competitor == null) {
                JOptionPane.showMessageDialog(this, "Competitor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                frame.showDashboard();
                return;
            }

            questions = manager.getQuizQuestions(competitor.getLevel());
            if (questions.size() != 5) {
                JOptionPane.showMessageDialog(this, "Quiz must contain exactly 5 questions.", "Error", JOptionPane.ERROR_MESSAGE);
                frame.showDashboard();
                return;
            }

            headerLabel.setText("Quiz for " + competitor.getCompetitorName().getFullName() +
                    " | CN " + competitor.getCompetitorId() +
                    " | Level: " + competitor.getLevel());

            showQuestion(0);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            frame.showDashboard();
        }
    }

    private void showQuestion(int i) {
        QuizQuestion q = questions.get(i);

        progressLabel.setText("Question " + (i + 1) + " of " + questions.size());
        questionLabel.setText("Q" + (i + 1) + ": " + q.getQuestionText());

        String[] opts = q.getOptions();
        for (int k = 0; k < optionButtons.length; k++) {
            optionButtons[k].setText(opts[k]);
        }

        group.clearSelection();
        if (selectedOption[i] >= 0) {
            optionButtons[selectedOption[i]].setSelected(true);
        }

        nextBtn.setEnabled(i < questions.size() - 1);
        finishBtn.setEnabled(i == questions.size() - 1 && selectedOption[i] >= 0);

        updateButtonsEnabled();
    }

    private void updateButtonsEnabled() {
        boolean answered = selectedOption[index] >= 0;
        if (index < questions.size() - 1) {
            nextBtn.setEnabled(answered);
            finishBtn.setEnabled(false);
        } else {
            nextBtn.setEnabled(false);
            finishBtn.setEnabled(answered);
        }
    }

    private void finishQuiz() {
        try {
            for (int i = 0; i < questions.size(); i++) {
                scores[i] = manager.scoreAnswer(selectedOption[i], questions.get(i).getCorrectIndex());
            }

            manager.updateCompetitorScores(competitorId, scores);

            QuizCompetitor updated = manager.findCompetitorInDb(competitorId);

            int correct = 0;
            for (int s : scores) correct += s;

            String msg = "Quiz submitted!\nCorrect answers: " + correct + "/5\n\n";
            if (updated != null) msg += updated.getFullDetails();

            JOptionPane.showMessageDialog(this, msg, "Done", JOptionPane.INFORMATION_MESSAGE);

            frame.showReportScreen();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "DB Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}