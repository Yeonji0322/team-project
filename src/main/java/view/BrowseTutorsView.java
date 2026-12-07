package view;

import interface_adapter.browse_tutors.*;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileController;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BrowseTutorsView extends JPanel implements ActionListener, BrowseTutorsViewModelListener {
    private final BrowseTutorsViewModel browseTutorsViewModel;

    private final JList<TutorListElement> tutorList;
    private final FiltersPanel filtersPanel;

    private BrowseTutorsController browseTutorsController = null;
    private ExpandTutorProfileController expandTutorProfileController = null;

    public BrowseTutorsView(BrowseTutorsViewModel browseTutorsViewModel) {
        this.browseTutorsViewModel = browseTutorsViewModel;
        this.browseTutorsViewModel.addListener(this);

        this.filtersPanel = new FiltersPanel();
        this.filtersPanel.addApplyButtonActionListener(e -> {
            browseTutorsController.execute(
                    filtersPanel.getProgramList(), filtersPanel.getCourseList(), filtersPanel.getMinRating(),
                    filtersPanel.getMaxRate(), browseTutorsViewModel.getState().getCurrentUserUsername());
        });

        this.tutorList = new JList<>();
        //ensure only one tutor can be selected at a time
        this.tutorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.tutorList.addListSelectionListener(e -> {
            if (tutorList.getSelectedValue() != null) {
                final BrowseTutorsState currentState = browseTutorsViewModel.getState();
                //get corresponding tutor username using index of selected tutor
                int index  = tutorList.getSelectedIndex();
                this.expandTutorProfileController.execute(currentState.getCurrentUserUsername(),
                        currentState.getTutorUsernames().get(index));
            }
        });

        final JScrollPane scrollPane = new JScrollPane(tutorList);

        final JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, filtersPanel, scrollPane);

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        this.add(splitPane);
    }

    public void stateChanged() {
        System.out.println("STATE CHANGED CALLED");

        setTutorListFields(browseTutorsViewModel.getState());
        setFiltersFields(browseTutorsViewModel.getState());
    }

    private void setFiltersFields(BrowseTutorsState state) {
        filtersPanel.setRateErrorField(state.getNotFloatError());
    }

    private void setTutorListFields(BrowseTutorsState state) {
        System.out.println("Updating tutor list...");
        System.out.println("Number of tutors: " + state.getTutors().size());

        tutorList.setListData(state.getTutors().toArray(new TutorListElement[0]));
    }

    public void actionPerformed(ActionEvent evt) {
        System.out.println("Click " + evt.getActionCommand());
    }

    public void setExpandTutorProfileController(ExpandTutorProfileController expandTutorProfileController) {
        this.expandTutorProfileController  = expandTutorProfileController;
    }

    public void setBrowseTutorsController(BrowseTutorsController browseTutorsController) {
        this.browseTutorsController = browseTutorsController;
    }
}