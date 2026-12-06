package use_case.display_saved_tutors;

/**
 * Input Boundary for actions related to displaying a list of current user's saved tutors
 */
public interface DisplaySavedTutorsInputBoundary {

    /**
     * Executes Browse Tutors Use Case
     * @param displaySavedTutorsInputData input data
     */
    void execute(DisplaySavedTutorsInputData displaySavedTutorsInputData);
}
