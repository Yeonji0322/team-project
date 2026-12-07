package use_case.display_saved_tutors;

import entities.Tutor;
import entities.User;

import use_case.browse_tutors.TutorOutputData;

import java.util.ArrayList;
import java.util.List;

/**
 * Interactor for Display Saved Tutors Use Case
 */
public class DisplaySavedTutorsInteractor implements DisplaySavedTutorsInputBoundary {
    private final DisplaySavedTutorsDataAccessInterface displaySavedTutorsDataAccessObject;
    private final DisplaySavedTutorsOutputBoundary displaySavedTutorsPresenter;

    public DisplaySavedTutorsInteractor(DisplaySavedTutorsDataAccessInterface displaySavedTutorsDataAccessObject,
                                        DisplaySavedTutorsOutputBoundary displaySavedTutorsPresenter) {
        this.displaySavedTutorsDataAccessObject = displaySavedTutorsDataAccessObject;
        this.displaySavedTutorsPresenter = displaySavedTutorsPresenter;
    }

    @Override
    public void execute(DisplaySavedTutorsInputData browseTutorsInputData) {
        final String currentUserUsername = browseTutorsInputData.getCurrentUserUsername();

        //return user by username
        final User currentUser =
                displaySavedTutorsDataAccessObject.getUser(currentUserUsername);

        //current user's saved tutors
        final List<Tutor> savedTutors = currentUser.getSavedTutors();

        final List<TutorOutputData> tutorOutputDataList = new ArrayList<>();

        for (Tutor tutor : savedTutors) {
            //put data into a simplified tutor object to reach interface adapter layer
            TutorOutputData tutorOutputData = new TutorOutputData(
                    tutor.getUsername(), tutor.getTutorName(), tutor.getYear(), tutor.getPrograms(),
                    tutor.getCourses(), tutor.getRating(), tutor.getRate());

            //add individual tutor output data into use case output data object
            tutorOutputDataList.add(tutorOutputData);
        }

        final DisplaySavedTutorsOutputData browseTutorsOutputData =
                new DisplaySavedTutorsOutputData(tutorOutputDataList, currentUserUsername);

        displaySavedTutorsPresenter.prepareSuccessView(browseTutorsOutputData);
    }
}