package quizapp.ui;

import quizapp.manager.Manager;
import quizapp.model.Level;
import quizapp.model.Name;
import quizapp.model.QuizCompetitor;

import javax.swing.*;
import java.awt.*;

public class CompetitorEditDialog extends JDialog {

    public CompetitorEditDialog(JFrame parent, Manager manager, QuizCompetitor competitor, Runnable onSaved) {
        super(parent, "Edit Competitor " + competitor.getCompetitorId(), true);
        setSize(520, 360);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10,10));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField firstField = new JTextField(competitor.getCompetitorName().getFirstName(), 15);
        JTextField middleField = new JTextField(
                competitor.getCompetitorName().getMiddleName() == null ? "" : competitor.getCompetitorName().getMiddleName(), 15);
        JTextField lastField = new JTextField(competitor.getCompetitorName().getLastName(), 15);

        JComboBox<Level> levelBox = new JComboBox<>(Level.values());
        levelBox.setSelectedItem(competitor.getLevel());

        JSpinner ageSpinner = new JSpinner(new SpinnerNumberModel(competitor.getAge(), 10, 120, 1));
        JTextField courseField = new JTextField(competitor.getCourse(), 15);

        int r=0;
        gbc.gridx=0; gbc.gridy=r; form.add(new JLabel("First name:"), gbc);
        gbc.gridx=1; form.add(firstField, gbc); r++;

        gbc.gridx=0; gbc.gridy=r; form.add(new JLabel("Middle name:"), gbc);
        gbc.gridx=1; form.add(middleField, gbc); r++;

        gbc.gridx=0; gbc.gridy=r; form.add(new JLabel("Last name:"), gbc);
        gbc.gridx=1; form.add(lastField, gbc); r++;

        gbc.gridx=0; gbc.gridy=r; form.add(new JLabel("Level:"), gbc);
        gbc.gridx=1; form.add(levelBox, gbc); r++;

        gbc.gridx=0; gbc.gridy=r; form.add(new JLabel("Age:"), gbc);
        gbc.gridx=1; form.add(ageSpinner, gbc); r++;

        gbc.gridx=0; gbc.gridy=r; form.add(new JLabel("Course:"), gbc);
        gbc.gridx=1; form.add(courseField, gbc); r++;

        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        buttons.add(cancelBtn);
        buttons.add(saveBtn);
        add(buttons, BorderLayout.SOUTH);

        cancelBtn.addActionListener(e -> dispose());

        saveBtn.addActionListener(e -> {
            try {
                String first = firstField.getText().trim();
                String middle = middleField.getText().trim();
                String last = lastField.getText().trim();
                Level level = (Level) levelBox.getSelectedItem();
                int age = (Integer) ageSpinner.getValue();
                String course = courseField.getText().trim();

                if (first.isBlank() || last.isBlank()) throw new IllegalArgumentException("First and last name required.");
                if (course.isBlank()) throw new IllegalArgumentException("Course required.");
                if (level == null) throw new IllegalArgumentException("Level required.");

                Name name = new Name(first, middle.isBlank()? null : middle, last);

                // Keep same ID + keep scores unchanged
                QuizCompetitor updated = new QuizCompetitor(
                        competitor.getCompetitorId(),
                        name,
                        level,
                        age,
                        course,
                        competitor.getScoreArray()
                );

                manager.updateCompetitorDetails(updated);

                if (onSaved != null) onSaved.run();
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Edit Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}