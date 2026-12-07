package interface_adapter.expand_tutor_profile;

import interface_adapter.ViewManagerModel;
import use_case.expand_tutor_profile.ExpandTutorProfileOutputBoundary;
import use_case.expand_tutor_profile.ExpandTutorProfileOutputData;

/**
 * the Presenter for the Expand Tutor Profile Use Case
 */
public class ExpandTutorProfilePresenter implements ExpandTutorProfileOutputBoundary {
    private final ExpandTutorProfileViewModel expandTutorProfileViewModel;

    private final ViewManagerModel viewManagerModel;

    public ExpandTutorProfilePresenter(
            ExpandTutorProfileViewModel expandTutorProfileViewModel, ViewManagerModel viewManagerModel) {
        this.expandTutorProfileViewModel = expandTutorProfileViewModel;
        this.viewManagerModel = viewManagerModel;
    }

    @Override
    public void prepareSuccessView(ExpandTutorProfileOutputData response) {
        final ExpandTutorProfileState expandTutorProfileState = expandTutorProfileViewModel.getState();

        //update expandTutorProfileState with tutor info, converted to strings where necessary
        expandTutorProfileState.setDisplayName(response.getDisplayName());
        expandTutorProfileState.setPrograms(response.getPrograms());
        expandTutorProfileState.setYear(Integer.toString(response.getYear()));
        expandTutorProfileState.setRate(Float.toString(response.getRate()));
        expandTutorProfileState.setCourses(response.getCourses());
        expandTutorProfileState.setDescription(response.getDescription());
        expandTutorProfileState.setContact(response.getContact());

        expandTutorProfileState.setCurrentUserUsername(response.getCurrentUserUsername());
        expandTutorProfileState.setTutorUsername(response.getTutorUsername());

        //notify state changed
        this.expandTutorProfileViewModel.notifyStateChanged();

       this.viewManagerModel.setState(expandTutorProfileViewModel.VIEW_NAME);
       this.viewManagerModel.notifyViewChanged();
    }

    @Override
    public void prepareFailView(String error) {
        //implement later
        //browseTutorsViewModel.getState().setPasswordError(error);
        //browseTutorsViewModel.notifyPasswordChangeUpdate();
    }
}