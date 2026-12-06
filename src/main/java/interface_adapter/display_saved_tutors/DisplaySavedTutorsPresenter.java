package interface_adapter.display_saved_tutors;

import use_case.display_saved_tutors.DisplaySavedTutorsOutputBoundary;
import use_case.display_saved_tutors.DisplaySavedTutorsOutputData;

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

        //update state with filtered tutors info
        displaySavedTutorsState.setSavedTutorsDisplayInfo(response.getSavedTutorsDisplayInfo());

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

