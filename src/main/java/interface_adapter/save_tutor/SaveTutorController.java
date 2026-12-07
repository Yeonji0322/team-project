package interface_adapter.save_tutor;

import use_case.save_tutor.SaveTutorInputBoundary;
import use_case.save_tutor.SaveTutorInputData;

public class SaveTutorController {
    private final SaveTutorInputBoundary saveTutorInteractor;

    public SaveTutorController(SaveTutorInputBoundary saveTutorInputBoundary) {
        this.saveTutorInteractor = saveTutorInputBoundary;
    }

    /**
     * Executes Save Tutor Use Case
     * @param currentUserUsername the username of the current user
     * @param tutorUsername the username of the tutor to save
     */
    public void execute(String currentUserUsername, String tutorUsername) {
        final SaveTutorInputData saveTutorInputData =
                new SaveTutorInputData(currentUserUsername, tutorUsername);

        saveTutorInteractor.execute(saveTutorInputData);
    }
}