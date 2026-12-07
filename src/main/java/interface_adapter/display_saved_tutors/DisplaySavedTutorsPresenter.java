package interface_adapter.display_saved_tutors;

import interface_adapter.browse_tutors.TutorListElement;
import use_case.browse_tutors.TutorOutputData;
import use_case.display_saved_tutors.DisplaySavedTutorsOutputBoundary;
import use_case.display_saved_tutors.DisplaySavedTutorsOutputData;

import java.util.ArrayList;
import java.util.List;

/**
 * the Presenter for the Browse Tutors Use Case
 */
public class DisplaySavedTutorsPresenter implements DisplaySavedTutorsOutputBoundary {
    private final DisplaySavedTutorsViewModel displaySavedTutorsViewModel;
    //not sure if logged in state should be cleared, but that's what this would be for
    //private final LoggedInViewModel loggedInViewModel;

    //this is to notify view changes
    //private final ViewManagerModel viewManagerModel;


    public DisplaySavedTutorsPresenter(DisplaySavedTutorsViewModel displaySavedTutorsViewModel) {
        this.displaySavedTutorsViewModel = displaySavedTutorsViewModel;
        //add other attributes once pr approved, also add to parameters
    }

    @Override
    public void prepareSuccessView(DisplaySavedTutorsOutputData response) {
        final DisplaySavedTutorsState displaySavedTutorsState = displaySavedTutorsViewModel.getState();

        final List<TutorListElement> tutors = new ArrayList<>();
        final List<String> tutorUsernames = new ArrayList<>();

        //convert data in each tutor output data to strings, and make a list of their usernames
        //to make sure the indexes match up
        for (TutorOutputData tutor : response.getSavedTutors()) {
            //only converting attributes that aren't already strings
            String year = Integer.toString(tutor.getYear());
            String rating = Float.toString(tutor.getRating());
            String rate = Float.toString(tutor.getRate());

            TutorListElement tutorListElement = new TutorListElement(
                    tutor.getDisplayName(), year, tutor.getPrograms(), tutor.getCourses(),
                    rating, rate);

            tutors.add(tutorListElement);
            tutorUsernames.add(tutor.getUsername());
        }

        //update state with saved tutors info
        displaySavedTutorsState.setTutors(tutors);
        displaySavedTutorsState.setTutorUsernames(tutorUsernames);

        //notify state changed
        this.displaySavedTutorsViewModel.notifyStateChanged();

        //switch to browse tutors view
        //add when view manager model added
        //this.viewManagerModel.setState(BrowseTutorsViewModel.VIEW_NAME);
        //this.viewManagerModel.notifyViewChanged();
    }

    @Override
    public void prepareFailView(String error) {
        //implement later
        //browseTutorsViewModel.getState().setPasswordError(error);
        //browseTutorsViewModel.notifyPasswordChangeUpdate();
    }
}

// and clear everything from the LoginViewModel's state
//this.loggedInViewModel.setState(new LoggedInState());
//this.loggedInViewModel.notifyStateChanged();

