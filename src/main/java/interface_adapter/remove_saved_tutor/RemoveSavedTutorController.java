package interface_adapter.remove_saved_tutor;

import use_case.remove_saved_tutor.RemoveSavedTutorInputBoundary;
import use_case.remove_saved_tutor.RemoveSavedTutorInputData;

public class RemoveSavedTutorController {
    private final RemoveSavedTutorInputBoundary removeSavedTutorInteractor;

    public RemoveSavedTutorController(RemoveSavedTutorInputBoundary removeSavedTutorInputBoundary) {
        this.removeSavedTutorInteractor = removeSavedTutorInputBoundary;
    }

    /**
     * Executes Remove Tutor Use Case
     * @param currentUserUsername the username of the current user
     * @param tutorUsername the username of the tutor to save
     */
    public void execute(String currentUserUsername, String tutorUsername) {
        final RemoveSavedTutorInputData removeSavedTutorInputData =
                new RemoveSavedTutorInputData(currentUserUsername, tutorUsername);

        removeSavedTutorInteractor.execute(removeSavedTutorInputData);
    }
}