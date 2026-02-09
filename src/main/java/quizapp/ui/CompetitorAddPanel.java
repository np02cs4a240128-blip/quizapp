package quizapp.ui;

import quizapp.manager.Manager;
import quizapp.model.Level;
import quizapp.model.Name;
import quizapp.model.QuizCompetitor;

import javax.swing.*;
import java.awt.*;

public class CompetitorAddPanel extends JPanel {

    public CompetitorAddPanel(Manager manager, AppFrame frame) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        JLabel title = new JLabel("Add Competitor", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(20f));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField idField = new JTextField(15);
        JTextField firstField = new JTextField(15);
        JTextField middleField = new JTextField(15);
        JTextField lastField = new JTextField(15);
        JComboBox<Level> levelBox = new JComboBox<>(Level.values());

        // Spinner for Age
        JSpinner ageSpinner = new JSpinner(new SpinnerNumberModel(18, 10, 120, 1));

        JTextField courseField = new JTextField(15);

        int row = 0;

        gbc.gridx=0; gbc.gridy=row; form.add(new JLabel("Competitor ID:"), gbc);
        gbc.gridx=1; form.add(idField, gbc); row++;

        gbc.gridx=0; gbc.gridy=row; form.add(new JLabel("First Name:"), gbc);
        gbc.gridx=1; form.add(firstField, gbc); row++;

        gbc.gridx=0; gbc.gridy=row; form.add(new JLabel("Middle Name (optional):"), gbc);
        gbc.gridx=1; form.add(middleField, gbc); row++;

        gbc.gridx=0; gbc.gridy=row; form.add(new JLabel("Last Name:"), gbc);
        gbc.gridx=1; form.add(lastField, gbc); row++;

        gbc.gridx=0; gbc.gridy=row; form.add(new JLabel("Level:"), gbc);
        gbc.gridx=1; form.add(levelBox, gbc); row++;

        gbc.gridx=0; gbc.gridy=row; form.add(new JLabel("Age:"), gbc);
        gbc.gridx=1; form.add(ageSpinner, gbc); row++;

        gbc.gridx=0; gbc.gridy=row; form.add(new JLabel("Course:"), gbc);
        gbc.gridx=1; form.add(courseField, gbc); row++;

        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton saveBtn = new JButton("Save Competitor");
        JButton backBtn = new JButton("Back");
        buttons.add(saveBtn);
        buttons.add(backBtn);
        add(buttons, BorderLayout.SOUTH);

        backBtn.addActionListener(e -> frame.showDashboard());

        saveBtn.addActionListener(e -> {
            try {
                int competitorId = Integer.parseInt(idField.getText().trim());

                String first = firstField.getText().trim();
                String middle = middleField.getText().trim();
                String last = lastField.getText().trim();
                Level level = (Level) levelBox.getSelectedItem();

                int age = (Integer) ageSpinner.getValue();
                String course = courseField.getText().trim();

                if (first.isBlank() || last.isBlank()) throw new IllegalArgumentException("First and last name are required.");
                if (course.isBlank()) throw new IllegalArgumentException("Course is required.");
                if (level == null) throw new IllegalArgumentException("Level is required.");

                // prevent duplicate ID
                QuizCompetitor existing = manager.findCompetitorInDb(competitorId);
                if (existing != null) throw new IllegalArgumentException("Competitor ID already exists.");

                int[] scores = new int[]{0,0,0,0,0}; // 5 questions

                Name name = new Name(first, middle.isBlank()? null : middle, last);
                QuizCompetitor competitor = new QuizCompetitor(competitorId, name, level, age, course, scores);

                manager.addCompetitor(competitor);

                int goQuiz = JOptionPane.showConfirmDialog(
                        this,
                        "Competitor saved.\n\nStart quiz now?",
                        "Saved",
                        JOptionPane.YES_NO_OPTION
                );

                // clear
                idField.setText("");
                firstField.setText("");
                middleField.setText("");
                lastField.setText("");
                courseField.setText("");
                ageSpinner.setValue(18);
                levelBox.setSelectedIndex(0);

                if (goQuiz == JOptionPane.YES_OPTION) {
                    frame.startQuizFor(competitorId);
                } else {
                    frame.showDashboard();
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Competitor ID must be an integer.", "Validation", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}