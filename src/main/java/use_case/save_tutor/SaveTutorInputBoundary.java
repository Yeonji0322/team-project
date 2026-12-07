package use_case.save_tutor;

/**
 * Input Boundary for actions related to saving a tutor
 */
public interface SaveTutorInputBoundary {
    /**
     * Executes Save Tutor Use Case
     * @param saveTutorInputData input data
     */
    void execute(SaveTutorInputData saveTutorInputData);
}
