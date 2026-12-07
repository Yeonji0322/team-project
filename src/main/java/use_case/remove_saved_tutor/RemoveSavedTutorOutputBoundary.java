package use_case.remove_saved_tutor;

/**
 * The output boundary for the Remove Tutor Use Case.
 */
public interface RemoveSavedTutorOutputBoundary {
    /**
     * Prepares the success view for the Remove Tutor Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(RemoveSavedTutorOutputData outputData);

    /**
     * Prepares the failure view for the Remove Tutor Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}