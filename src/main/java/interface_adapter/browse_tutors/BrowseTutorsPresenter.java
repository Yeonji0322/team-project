package interface_adapter.browse_tutors;

import use_case.browse_tutors.BrowseTutorsOutputBoundary;
import use_case.browse_tutors.BrowseTutorsOutputData;
import use_case.browse_tutors.TutorOutputData;

import java.util.ArrayList;
import java.util.List;

/**
 * the Presenter for the Browse Tutors Use Case
 */
public class BrowseTutorsPresenter implements BrowseTutorsOutputBoundary {
    private final BrowseTutorsViewModel browseTutorsViewModel;
    //not sure if logged in state should be cleared, but that's what this would be for
    //private final LoggedInViewModel loggedInViewModel;

    //this is to notify view changes
    //private final ViewManagerModel viewManagerModel;


    public BrowseTutorsPresenter(BrowseTutorsViewModel browseTutorsViewModel) {
        this.browseTutorsViewModel = browseTutorsViewModel;
        //add other attributes once pr approved, also add to parameters
    }

    @Override
    public void prepareSuccessView(BrowseTutorsOutputData response) {
        final BrowseTutorsState browseTutorsState = browseTutorsViewModel.getState();

        //update state with current user username
        browseTutorsState.setCurrentUserUsername(response.getCurrentUserUsername());

        final List<TutorListElement> tutors = new ArrayList<>();
        final List<String> tutorUsernames = new ArrayList<>();

        //convert data in each tutor output data to strings, and make a list of their usernames
        //to make sure the indexes match up
        for (TutorOutputData tutor : response.getTutors()) {
            //only converting attributes that aren't already strings
            String year = Integer.toString(tutor.getYear());
            String rating = Float.toString(tutor.getRating());
            String rate =  Float.toString(tutor.getRate());

            TutorListElement tutorListElement = new TutorListElement(
                    tutor.getDisplayName(), year, tutor.getPrograms(), tutor.getCourses(),
                    rating, rate);

            tutors.add(tutorListElement);
            tutorUsernames.add(tutor.getUsername());
        }

        //update state with filtered tutors info
        browseTutorsState.setTutors(tutors);
        browseTutorsState.setTutorUsernames(tutorUsernames);

        //update state with applied filters
        browseTutorsState.setRequiredPrograms(response.getRequiredPrograms());
        browseTutorsState.setRequiredCourses(response.getRequiredCourses());
        //convert floats to strings before setting
        browseTutorsState.setMinRating(Float.toString(response.getMinRating()));
        browseTutorsState.setMaxRate(Float.toString(response.getMaxRate()));

        //notify state changed
        this.browseTutorsViewModel.notifyStateChanged();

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

