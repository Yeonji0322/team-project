package interface_adapter.save_tutor;

import interface_adapter.expand_tutor_profile.ExpandTutorProfileState;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileViewModel;
import use_case.save_tutor.SaveTutorOutputBoundary;
import use_case.save_tutor.SaveTutorOutputData;

/**
 * the Presenter for the Save Tutor Use Case
 */
public class SaveTutorPresenter implements SaveTutorOutputBoundary {
    private final ExpandTutorProfileViewModel expandTutorProfileViewModel;

    //this is to notify view changes
    //private final ViewManagerModel viewManagerModel;

    public SaveTutorPresenter(ExpandTutorProfileViewModel saveTutorViewModel) {
        this.expandTutorProfileViewModel = saveTutorViewModel;
        //add other attributes once pr approved, also add to parameters
    }

    @Override
    public void prepareSuccessView(SaveTutorOutputData response) {
        final ExpandTutorProfileState expandTutorProfileState = expandTutorProfileViewModel.getState();

        //update saveTutorState with tutor username to display in confirmation message
        expandTutorProfileState.setSuccessMessage(response.getSuccessMessage());

        //notify state changed
        this.expandTutorProfileViewModel.notifyStateChanged();

        //open tutor profile panel view
        //add when view manager model added
        //this.viewManagerModel.setState(BrowseTutorsViewModel.VIEW_NAME);
        //this.viewManagerModel.notifyViewChanged();
        //not sure if i need this?
    }

    @Override
    public void prepareFailView(String error) {
        expandTutorProfileViewModel.getState().setNotFoundError(error);
        expandTutorProfileViewModel.notifyStateChanged();
    }
}