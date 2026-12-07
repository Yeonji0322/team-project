package use_case.display_saved_tutors;

import entity.Tutor;
import entity.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

        //to put into output data, since entities can't go there **changed to map from list
        final Map<String, Map<String, Object>> filteredTutorsDisplayInfo = new HashMap<>();

        //format info in tutor
        //could be better...maybe every attribute is its own output data field and the keys are usernames?
        for (Tutor tutor : savedTutors) {
            Map<String, Object> attributes = new HashMap<>();
            attributes.put("display name", tutor.getTutorName());
            attributes.put("year", tutor.getYear());
            attributes.put("programs", tutor.getPrograms());
            attributes.put("courses", tutor.getCourses());
            attributes.put("rating", Float.toString(tutor.getRating()));
            attributes.put("rate", Float.toString(tutor.getRate()));
            filteredTutorsDisplayInfo.put("tutor", attributes);
        }

        final DisplaySavedTutorsOutputData browseTutorsOutputData =
                new DisplaySavedTutorsOutputData(filteredTutorsDisplayInfo, currentUserUsername);

        displaySavedTutorsPresenter.prepareSuccessView(browseTutorsOutputData);
    }
}