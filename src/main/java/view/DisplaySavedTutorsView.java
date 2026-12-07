package view;

import interface_adapter.browse_tutors.BrowseTutorsState;
import interface_adapter.browse_tutors.TutorListElement;
import interface_adapter.display_saved_tutors.DisplaySavedTutorsState;
import interface_adapter.display_saved_tutors.DisplaySavedTutorsViewModel;
import interface_adapter.display_saved_tutors.DisplaySavedTutorsViewModelListener;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DisplaySavedTutorsView extends JPanel implements ActionListener, DisplaySavedTutorsViewModelListener {
    private final DisplaySavedTutorsViewModel displaySavedTutorsViewModel;

    private final JList<TutorListElement> tutorList;
    private ExpandTutorProfileController expandTutorProfileController = null;

    public  DisplaySavedTutorsView(DisplaySavedTutorsViewModel displaySavedTutorsViewModel) {
        this.displaySavedTutorsViewModel = displaySavedTutorsViewModel;
        this.displaySavedTutorsViewModel.addListener(this);

        this.tutorList = new JList<>();
        //ensure only one tutor can be selected at a time
        this.tutorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tutorList.addListSelectionListener(e -> {
            if (tutorList.getSelectedValue() != null) {
                final DisplaySavedTutorsState currentState = displaySavedTutorsViewModel.getState();
                //get corresponding tutor username using index of selected tutor
                int index  = tutorList.getSelectedIndex();
                this.expandTutorProfileController.execute(currentState.getCurrentUserUsername(),
                        currentState.getTutorUsernames().get(index));
            }
        });

        final JScrollPane scrollPane = new JScrollPane(tutorList);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.add(scrollPane);
    }

    public void setExpandTutorProfileController(ExpandTutorProfileController expandTutorProfileController) {
        this.expandTutorProfileController  = expandTutorProfileController;
    }

    public void stateChanged() {
        setTutorListFields(displaySavedTutorsViewModel.getState());
    }

    private void setTutorListFields(DisplaySavedTutorsState state) {
        tutorList.setListData(state.getTutors().toArray(new TutorListElement[0]));
    }

    public void actionPerformed(ActionEvent evt) {
        System.out.println("Click " + evt.getActionCommand());
    }
}