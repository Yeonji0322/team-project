package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class FiltersPanel extends JPanel {
    private final JTextField maxRateField =  new JTextField(3);
    private final JSlider minRating = new JSlider(0, 5, 0);

    private final List<String> programList = new ArrayList<>();
    private final List<String> courseList = new ArrayList<>();
    private final JLabel programDisplay = new JLabel(" ");
    private final JLabel courseDisplay = new JLabel(" ");

    private final JButton applyButton = new JButton("Apply Filters");

    private final JLabel rateErrorField = new JLabel();

    //make filters panel
    //programs text field with label to left and chosen courses on bottom
    //same for courses
    //for now just text fields for price and rating
    //"apply" button with action listener that calls browse tutors use case w inputs as args
    public FiltersPanel() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel programs = new JLabel("Filter Programs:");
        programs.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.add(programs);
        this.add(Box.createRigidArea(new Dimension(0, 3)));

        JTextField requiredProgramField = new JTextField(6);
        JPanel programLayout = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        programLayout.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addProgramButton = new JButton("+ADD");
        JButton clearProgramsButton = new JButton("CLEAR");

        addProgramButton.addActionListener(e -> {
            String program = requiredProgramField.getText().trim();
            if (!program.isEmpty() && programList.size() < 3) {
                programList.add(program);
                showLists();
            }
        });

        clearProgramsButton.addActionListener(e -> {
            if (!programList.isEmpty()) {
                programList.clear();
                showLists();
            }
        });

        programLayout.add(requiredProgramField);
        programLayout.add(addProgramButton);
        programLayout.add(clearProgramsButton);
        programLayout.setMaximumSize(new Dimension(Integer.MAX_VALUE, programLayout.getPreferredSize().height));
        this.add(programLayout);
        this.add(programDisplay);
        this.add(Box.createRigidArea(new Dimension(0, 3)));

        JLabel courses = new JLabel("Filter Courses:");
        courses.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.add(courses);
        this.add(Box.createRigidArea(new Dimension(0, 3)));

        JTextField requiredCourseField = new JTextField(6);
        JPanel courseLayout = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        courseLayout.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton addCourseButton = new JButton("+ADD");
        JButton clearCoursesButton = new JButton("CLEAR");

        addCourseButton.addActionListener(e -> {
            String course = requiredCourseField.getText().trim();
            if (!course.isEmpty()) {
                courseList.add(course);
                showLists();
            }
        });

        clearCoursesButton.addActionListener(e -> {
            if (!courseList.isEmpty()) {
                courseList.clear();
                showLists();
            }
        });

        courseLayout.add(requiredCourseField);
        courseLayout.add(addCourseButton);
        courseLayout.add(clearCoursesButton);
        courseLayout.setMaximumSize(new Dimension(Integer.MAX_VALUE, courseLayout.getPreferredSize().height));
        this.add(courseLayout);
        this.add(courseDisplay);
        this.add(Box.createRigidArea(new Dimension(0, 3)));

        JLabel rate = new JLabel("Maximum Charge/Hour (CAD):");
        rate.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.add(rate);
        this.add(Box.createRigidArea(new Dimension(0, 3)));

        maxRateField.setMaximumSize(maxRateField.getPreferredSize());
        maxRateField.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.add(maxRateField);
        this.add(rateErrorField);
        this.add(Box.createRigidArea(new Dimension(0, 6)));

        JLabel rating = new JLabel("Minimum Rating:");
        rating.setAlignmentX(Component.LEFT_ALIGNMENT);
        this.add(rating);
        this.add(Box.createRigidArea(new Dimension(0, 6)));

        minRating.setAlignmentX(Component.LEFT_ALIGNMENT);
        minRating.setMajorTickSpacing(1);
        minRating.setSnapToTicks(true);
        minRating.setPaintTicks(true);
        minRating.setPaintLabels(true);
        this.add(minRating);
        this.add(Box.createRigidArea(new Dimension(0, 6)));

        this.add(applyButton);
    }

    public void addApplyButtonActionListener(ActionListener listener) {
        applyButton.addActionListener(listener);
    }

    public void setRateErrorField(String error) {
        rateErrorField.setText(error);
    }

    private void showLists() {
        programDisplay.setText(programList.isEmpty() ? " " : String.join("  ", programList));
        courseDisplay.setText(courseList.isEmpty() ? " " : String.join("  ", courseList));
    }

    public List<String> getProgramList() {
        return programList;
    }

    public List<String> getCourseList() {
        return courseList;
    }

    public int getMinRating() {
        return minRating.getValue();
    }

    public String getMaxRate() {
        return  maxRateField.getText();
    }
}
