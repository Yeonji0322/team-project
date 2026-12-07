package use_case.expand_tutor_profile;

import entities.Tutor;

import java.util.ArrayList;
import java.util.List;

/**
 * Interactor for Expand Tutor Profile Use Case
 */
public class ExpandTutorProfileInteractor implements ExpandTutorProfileInputBoundary {
    private final ExpandTutorProfileDataAccessInterface expandTutorProfileDataAccessObject;
    private final ExpandTutorProfileOutputBoundary expandTutorProfilePresenter;

    public ExpandTutorProfileInteractor(ExpandTutorProfileDataAccessInterface expandTutorProfileDataAccessObject,
                                        ExpandTutorProfileOutputBoundary expandTutorProfilePresenter) {
        this.expandTutorProfileDataAccessObject = expandTutorProfileDataAccessObject;
        this.expandTutorProfilePresenter = expandTutorProfilePresenter;
    }

    @Override
    public void execute(ExpandTutorProfileInputData expandTutorProfileInputData) {
        //return tutor by username
        final Tutor tutor = expandTutorProfileDataAccessObject.getTutor(
                expandTutorProfileInputData.getTutorUsername());

        ExpandTutorProfileOutputData outputData = new ExpandTutorProfileOutputData(
                tutor.getTutorName(), tutor.getPrograms(), tutor.getYear(), tutor.getRate(), tutor.getCourses(),
                tutor.getDescription(), tutor.getContact(), expandTutorProfileInputData.getCurrentUserUsername(),
                expandTutorProfileInputData.getTutorUsername());

        expandTutorProfilePresenter.prepareSuccessView(outputData);
    }
}

/*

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
 */