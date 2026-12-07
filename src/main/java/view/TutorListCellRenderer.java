package view;

import interface_adapter.browse_tutors.TutorListElement;

import javax.swing.*;
import java.awt.*;

public class TutorListCellRenderer extends JLabel implements ListCellRenderer<TutorListElement> {
    private final JLabel displayNameLabel = new JLabel();
    private final JLabel yearLabel = new JLabel();
    private final JLabel programsLabel = new JLabel();
    private final JLabel coursesLabel = new JLabel();
    private final JLabel ratingLabel = new JLabel();
    private final JLabel rateLabel = new JLabel();

    public TutorListCellRenderer() {
        displayNameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        yearLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        programsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        coursesLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        ratingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        rateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        setOpaque(true);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        add(displayNameLabel);
        add(programsLabel);
        add(yearLabel);
        add(rateLabel);
        add(coursesLabel);
        add(ratingLabel);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends TutorListElement> jList,
                                                  TutorListElement tutorListElement,
                                                  int index, boolean isSelected, boolean cellHasFocus) {
        displayNameLabel.setText(tutorListElement.getDisplayName());
        programsLabel.setText("Programs: " + String.join(", ", tutorListElement.getPrograms()));
        yearLabel.setText("Year: " + tutorListElement.getYear());
        rateLabel.setText("Charge/Hour: $" + tutorListElement.getRate() + "CAD");
        coursesLabel.setText("Courses: " + String.join(", ", tutorListElement.getCourses()));
        ratingLabel.setText("Rating: " + tutorListElement.getRating());

        return this;
    }
}
