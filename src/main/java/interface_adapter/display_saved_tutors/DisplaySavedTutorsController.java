package interface_adapter.display_saved_tutors;

import use_case.display_saved_tutors.DisplaySavedTutorsInputBoundary;
import use_case.display_saved_tutors.DisplaySavedTutorsInputData;

public class DisplaySavedTutorsController {
    private final DisplaySavedTutorsInputBoundary displaySavedTutorsUseCaseInteractor;

    public DisplaySavedTutorsController(DisplaySavedTutorsInputBoundary displaySavedTutorsInputBoundary) {
        this.displaySavedTutorsUseCaseInteractor = displaySavedTutorsInputBoundary;
    }

    /**
     * Executes Display Saved Tutors Use Case
     * @param currentUserUsername the username of the current user
     */
    public void execute(String currentUserUsername) {
        final DisplaySavedTutorsInputData displaySavedTutorsInputData =
                new DisplaySavedTutorsInputData(currentUserUsername);

        displaySavedTutorsUseCaseInteractor.execute(displaySavedTutorsInputData);
    }
}
