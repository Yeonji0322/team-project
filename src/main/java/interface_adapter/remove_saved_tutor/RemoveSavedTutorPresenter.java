package interface_adapter.remove_saved_tutor;

import interface_adapter.ViewManagerModel;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileState;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileViewModel;
import use_case.remove_saved_tutor.RemoveSavedTutorOutputBoundary;
import use_case.remove_saved_tutor.RemoveSavedTutorOutputData;

/**
 * the Presenter for the Remove Tutor Use Case
 */
public class RemoveSavedTutorPresenter implements RemoveSavedTutorOutputBoundary {
    private final ExpandTutorProfileViewModel expandTutorProfileViewModel;

    private final ViewManagerModel viewManagerModel;

    public RemoveSavedTutorPresenter(
            ExpandTutorProfileViewModel saveTutorViewModel, ViewManagerModel viewManagerModel) {
        this.expandTutorProfileViewModel = saveTutorViewModel;
        this.viewManagerModel = viewManagerModel;
    }

    @Override
    public void prepareSuccessView(RemoveSavedTutorOutputData response) {
        final ExpandTutorProfileState expandTutorProfileState = expandTutorProfileViewModel.getState();

        //update saveTutorState with tutor username to display in confirmation message
        expandTutorProfileState.setSuccessMessage(response.getSuccessMessage());
        //update state that this tutor has been removed
        expandTutorProfileState.setSaved(false);

        //notify state changed
        this.expandTutorProfileViewModel.notifyStateChanged();

        this.viewManagerModel.setState(expandTutorProfileViewModel.VIEW_NAME);
        this.viewManagerModel.notifyViewChanged();
    }

    @Override
    public void prepareFailView(String error) {
        expandTutorProfileViewModel.getState().setNotFoundError(error);
        expandTutorProfileViewModel.notifyStateChanged();
    }
}