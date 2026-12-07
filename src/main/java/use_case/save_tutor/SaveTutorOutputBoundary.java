package use_case.save_tutor;

/**
 * The output boundary for the Save Tutor Use Case.
 */
public interface SaveTutorOutputBoundary {
    /**
     * Prepares the success view for the Save Tutor Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(SaveTutorOutputData outputData);

    /**
     * Prepares the failure view for the Save Tutor Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}