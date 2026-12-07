package use_case.save_tutor;

import entities.Tutor;
import entities.User;

/**
 * Interactor for Save Tutor Use Case
 */
public class SaveTutorInteractor implements SaveTutorInputBoundary {
    private final SaveTutorDataAccessInterface saveTutorDataAccessObject;
    private final SaveTutorOutputBoundary saveTutorPresenter;

    public SaveTutorInteractor(SaveTutorDataAccessInterface saveTutorDataAccessInterface,
                               SaveTutorOutputBoundary saveTutorPresenter) {
        this.saveTutorDataAccessObject = saveTutorDataAccessInterface;
        this.saveTutorPresenter = saveTutorPresenter;
    }

    @Override
    public void execute(SaveTutorInputData saveTutorInputData) {
        final String tutorUsername = saveTutorInputData.getTutorUsername();

        //check tutor exists
        if (!saveTutorDataAccessObject.existsByName(tutorUsername)) {
            saveTutorPresenter.prepareFailView("Tutor account no longer exists.");
        }
        else {
            //return user by username
            final User user = saveTutorDataAccessObject.getUser(saveTutorInputData.getCurrentUserUsername());

            saveTutorDataAccessObject.addTutor(user, tutorUsername);

            SaveTutorOutputData outputData = new SaveTutorOutputData("Tutor saved successfully.");

            saveTutorPresenter.prepareSuccessView(outputData);
        }
    }
}