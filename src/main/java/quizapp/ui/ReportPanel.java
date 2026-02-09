package quizapp.ui;

import quizapp.manager.Manager;
import quizapp.model.QuizCompetitor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class ReportPanel extends JPanel {

    private final Manager manager;
    private final AppFrame frame;

    private final DefaultTableModel model;
    private final JTable table;

    private final JLabel totalLabel = new JLabel("Total competitors: 0");
    private final JLabel topLabel = new JLabel("Top performer: -");
    private final JTextArea freqArea = new JTextArea(6, 30);

    public ReportPanel(Manager manager, AppFrame frame) {
        this.manager = manager;
        this.frame = frame;

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Competition Report", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(20f));
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new Object[]{"Competitor ID", "Name", "Level", "Age", "Course", "Scores", "Overall"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // report table should not be editable
            }
        };

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Right panel: summary
        JPanel right = new JPanel(new BorderLayout(10, 10));

        JPanel summary = new JPanel(new GridLayout(0, 1, 6, 6));
        summary.setBorder(BorderFactory.createTitledBorder("Summary"));
        summary.add(totalLabel);
        summary.add(topLabel);

        right.add(summary, BorderLayout.NORTH);

        freqArea.setEditable(false);
        freqArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane freqScroll = new JScrollPane(freqArea);
        freqScroll.setBorder(BorderFactory.createTitledBorder("Score Frequencies (0/1)"));
        right.add(freqScroll, BorderLayout.CENTER);

        add(right, BorderLayout.EAST);

        // bottom buttons
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton refreshBtn = new JButton("Refresh");
        JButton backBtn = new JButton("Back");
        bottom.add(refreshBtn);
        bottom.add(backBtn);
        add(bottom, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> refresh());
        backBtn.addActionListener(e -> frame.showScreen(AppFrame.DASHBOARD));
    }

    public void refresh() {
        try {
            manager.loadCompetitors();

            // table
            model.setRowCount(0);
            for (QuizCompetitor c : manager.getCompetitorList().getAll()) {
                model.addRow(new Object[]{
                        c.getCompetitorId(),
                        c.getCompetitorName().getFullName(),
                        c.getLevel().name(),
                        c.getAge(),
                        c.getCourse(),
                        c.scoresAsString(),
                        String.format("%.1f", c.getOverallScore())
                });
            }

            // summary
            int total = manager.getCompetitorList().getTotalCompetitors();
            totalLabel.setText("Total competitors: " + total);

            QuizCompetitor top = manager.getCompetitorList().getTopPerformer();
            if (top == null) {
                topLabel.setText("Top performer: -");
            } else {
                topLabel.setText("Top performer: " + top.getCompetitorName().getFullName()
                        + " (" + String.format("%.1f", top.getOverallScore()) + ")");
            }

            // frequency
            Map<Integer, Integer> freq = manager.getCompetitorList().getScoreFrequencies();
            StringBuilder sb = new StringBuilder();
            sb.append("Score: 0  1\n");
            sb.append("Freq : ")
              .append(freq.getOrDefault(0, 0)).append("  ")
              .append(freq.getOrDefault(1, 0)).append("\n");
            freqArea.setText(sb.toString());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Report Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}