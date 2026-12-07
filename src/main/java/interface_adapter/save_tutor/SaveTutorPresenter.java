package interface_adapter.save_tutor;

import interface_adapter.ViewManagerModel;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileState;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileViewModel;
import use_case.save_tutor.SaveTutorOutputBoundary;
import use_case.save_tutor.SaveTutorOutputData;

/**
 * the Presenter for the Save Tutor Use Case
 */
public class SaveTutorPresenter implements SaveTutorOutputBoundary {
    private final ExpandTutorProfileViewModel expandTutorProfileViewModel;

    private final ViewManagerModel viewManagerModel;

    public SaveTutorPresenter(
            ExpandTutorProfileViewModel saveTutorViewModel,  ViewManagerModel viewManagerModel) {
        this.expandTutorProfileViewModel = saveTutorViewModel;
        this.viewManagerModel = viewManagerModel;
    }

    @Override
    public void prepareSuccessView(SaveTutorOutputData response) {
        final ExpandTutorProfileState expandTutorProfileState = expandTutorProfileViewModel.getState();

        //update saveTutorState with tutor username to display in confirmation message
        expandTutorProfileState.setSuccessMessage(response.getSuccessMessage());
        //update state that this tutor has been saved
        expandTutorProfileState.setSaved(true);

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