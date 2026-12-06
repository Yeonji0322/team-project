package use_case.display_saved_tutors;

/**
 * The output boundary for the Browse Tutors Use Case.
 */

public interface DisplaySavedTutorsOutputBoundary {
    /**
     * Prepares the success view for the Browse Tutors Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(DisplaySavedTutorsOutputData outputData);

    /**
     * Prepares the failure view for the Browse Tutors Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}
