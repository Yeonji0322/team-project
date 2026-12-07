package use_case.remove_saved_tutor;

import entities.User;

/**
 * Interactor for Remove Tutor Use Case
 */
public class RemoveSavedTutorInteractor implements RemoveSavedTutorInputBoundary {
    private final RemoveSavedTutorDataAccessInterface removeSavedTutorDataAccessObject;
    private final RemoveSavedTutorOutputBoundary removeSavedTutorPresenter;

    public RemoveSavedTutorInteractor(RemoveSavedTutorDataAccessInterface removeSavedTutorDataAccessInterface,
                                      RemoveSavedTutorOutputBoundary removeSavedTutorPresenter) {
        this.removeSavedTutorDataAccessObject = removeSavedTutorDataAccessInterface;
        this.removeSavedTutorPresenter = removeSavedTutorPresenter;
    }

    @Override
    public void execute(RemoveSavedTutorInputData removeSavedTutorInputData) {
        final String tutorUsername = removeSavedTutorInputData.getTutorUsername();

        //check tutor exists
        if (!removeSavedTutorDataAccessObject.existsByName(tutorUsername)) {
            removeSavedTutorPresenter.prepareFailView("Tutor account no longer exists.");
        }
        else {
            //return user by username
            final User user = removeSavedTutorDataAccessObject.getUser(removeSavedTutorInputData.getCurrentUserUsername());

            removeSavedTutorDataAccessObject.removeTutor(user, tutorUsername);

            RemoveSavedTutorOutputData outputData = new RemoveSavedTutorOutputData("Tutor removed successfully.");

            removeSavedTutorPresenter.prepareSuccessView(outputData);
        }
    }
}