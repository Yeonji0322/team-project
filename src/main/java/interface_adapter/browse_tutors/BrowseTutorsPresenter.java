package interface_adapter.browse_tutors;

import use_case.browse_tutors.BrowseTutorsOutputBoundary;
import use_case.browse_tutors.BrowseTutorsOutputData;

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

        //update state with filtered tutors info
        browseTutorsState.setFilteredTutorsDisplayInfo(response.getFilteredTutorsDisplayInfo());

        //update state with applied filters
        browseTutorsState.setRequiredPrograms(response.getRequiredPrograms());
        browseTutorsState.setRequiredCourses(response.getRequiredCourses());
        browseTutorsState.setMinRating(response.getMinRating());
        browseTutorsState.setMaxRate(response.getMaxRate());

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

