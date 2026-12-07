package view;

import interface_adapter.browse_tutors.BrowseTutorsState;
import interface_adapter.browse_tutors.BrowseTutorsViewModel;
import interface_adapter.browse_tutors.BrowseTutorsViewModelListener;
import interface_adapter.browse_tutors.TutorListElement;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileController;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BrowseTutorsView extends JPanel implements ActionListener, BrowseTutorsViewModelListener {
    private final BrowseTutorsViewModel browseTutorsViewModel;

    private final JList<TutorListElement> tutorList;
    final JPanel filtersPanel;

    private final JLabel filtersTitle = new JLabel("Filters");
    private final JTextField requiredCourseField = new JTextField();

    //private final controller = null;
    private ExpandTutorProfileController expandTutorProfileController = null;

    public BrowseTutorsView(BrowseTutorsViewModel browseTutorsViewModel) {
        this.browseTutorsViewModel = browseTutorsViewModel;
        this.browseTutorsViewModel.addListener(this);

        //make filters panel
            //programs text field with label to left and chosen courses on bottom
            //same for courses
            //for now just text fields for price and rating
            //"apply" button with action listener that calls browse tutors use case w inputs as args
        this.filtersPanel = new JPanel();

        this.tutorList = new JList<>();
        //ensure only one tutor can be selected at a time
        this.tutorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tutorList.addListSelectionListener(e -> {
            if (tutorList.getSelectedValue() != null) {
                final BrowseTutorsState currentState = browseTutorsViewModel.getState();
                //get corresponding tutor username using index of selected tutor
                int index  = tutorList.getSelectedIndex();
                this.expandTutorProfileController.execute(currentState.getTutorUsernames().get(index));
            }
        });

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        final JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, filtersPanel, tutorList);

        this.add(splitPane);
    }

    public void stateChanged() {
        setTutorListFields(browseTutorsViewModel.getState());
    }

    private void setFiltersFields(BrowseTutorsState state) {

    }

    private void setTutorListFields(BrowseTutorsState state) {
        tutorList.setListData(state.getTutors().toArray(new TutorListElement[0]));
    }

    public void actionPerformed(ActionEvent evt) {
        System.out.println("Click " + evt.getActionCommand());
    }

    public void setExpandTutorProfileController(ExpandTutorProfileController expandTutorProfileController) {
        this.expandTutorProfileController  = expandTutorProfileController;
    }
}