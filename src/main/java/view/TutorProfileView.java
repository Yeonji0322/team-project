package view;

import interface_adapter.expand_tutor_profile.ExpandTutorProfileState;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileViewModel;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileViewModelListener;
import interface_adapter.remove_saved_tutor.RemoveSavedTutorController;
import interface_adapter.save_tutor.SaveTutorController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TutorProfileView extends JPanel implements ActionListener, ExpandTutorProfileViewModelListener {
    private final ExpandTutorProfileViewModel expandTutorProfileViewModel;

    private final TutorProfilePanel tutorProfilePanel;
    private final JButton changeSaved = new JButton();

    private SaveTutorController saveTutorController = null;
    private RemoveSavedTutorController removeSavedTutorController = null;

    final ExpandTutorProfileState state;

    public TutorProfileView(ExpandTutorProfileViewModel expandTutorProfileViewModel) {
        this.expandTutorProfileViewModel = expandTutorProfileViewModel;
        this.expandTutorProfileViewModel.addListener(this);

        this.state = expandTutorProfileViewModel.getState();

        this.tutorProfilePanel = new TutorProfilePanel();

        if (!state.isSaved()) {
            changeSaved.setText("Save Tutor");
            changeSaved.addActionListener(e -> {
                saveTutorController.execute(state.getCurrentUserUsername(), state.getTutorUsername());
            });
        }
        else {
            changeSaved.setText("Remove Tutor");
            changeSaved.addActionListener(e -> {
                removeSavedTutorController.execute(state.getCurrentUserUsername(), state.getTutorUsername());
            });
        }

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.add(this.tutorProfilePanel);
        this.add(this.changeSaved);
    }

    public void setSaveTutorController(SaveTutorController saveTutorController) {
        this.saveTutorController = saveTutorController;
    }

    public void setRemoveSavedTutorController(RemoveSavedTutorController removeSavedTutorController) {
        this.removeSavedTutorController = removeSavedTutorController;
    }

    public void stateChanged() {
        tutorProfilePanel.showProfile(state.getDisplayName(), (ArrayList<String>) state.getPrograms(),
                Integer.parseInt(state.getYear()), (int) Float.parseFloat(state.getRate()),
                (ArrayList<String>) state.getCourses(), state.getDescription(), state.getContact());
    }

    public void actionPerformed(ActionEvent evt) {
        System.out.println("Click " + evt.getActionCommand());
    }
}

/*
private final BrowseTutorsViewModel browseTutorsViewModel;

    private final JList<TutorListElement> tutorList;
    private final FiltersPanel filtersPanel;

    private BrowseTutorsController browseTutorsController;
    private ExpandTutorProfileController expandTutorProfileController = null;

    public BrowseTutorsView(BrowseTutorsViewModel browseTutorsViewModel) {
        this.browseTutorsViewModel = browseTutorsViewModel;
        this.browseTutorsViewModel.addListener(this);
 */
