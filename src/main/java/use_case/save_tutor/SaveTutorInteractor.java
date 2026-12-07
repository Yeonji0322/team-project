package use_case.save_tutor;

import entity.Tutor;
import entity.User;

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
            final User user = saveTutorDataAccessObject.getUser(tutorUsername);

            saveTutorDataAccessObject.addTutor(user, tutorUsername);

            SaveTutorOutputData outputData = new SaveTutorOutputData("Tutor saved successfully.");

            saveTutorPresenter.prepareSuccessView(outputData);
        }
    }
}