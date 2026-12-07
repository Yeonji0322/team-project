package interface_adapter.expand_tutor_profile;

import use_case.expand_tutor_profile.ExpandTutorProfileOutputBoundary;
import use_case.expand_tutor_profile.ExpandTutorProfileOutputData;

/**
 * the Presenter for the Expand Tutor Profile Use Case
 */
public class ExpandTutorProfilePresenter implements ExpandTutorProfileOutputBoundary {
    private final ExpandTutorProfileViewModel expandTutorProfileViewModel;

    //this is to notify view changes
    //private final ViewManagerModel viewManagerModel;

    public ExpandTutorProfilePresenter(ExpandTutorProfileViewModel expandTutorProfileViewModel) {
        this.expandTutorProfileViewModel = expandTutorProfileViewModel;
        //add other attributes once pr approved, also add to parameters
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
        //implement later
        //browseTutorsViewModel.getState().setPasswordError(error);
        //browseTutorsViewModel.notifyPasswordChangeUpdate();
    }
}