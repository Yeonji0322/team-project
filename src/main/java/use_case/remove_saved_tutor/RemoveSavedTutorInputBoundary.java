package use_case.remove_saved_tutor;

/**
 * Input Boundary for actions related to removing a tutor
 */
public interface RemoveSavedTutorInputBoundary {
    /**
     * Executes Remove Tutor Use Case
     * @param removeSavedTutorInputData input data
     */
    void execute(RemoveSavedTutorInputData removeSavedTutorInputData);
}
