package use_case.browse_tutors;
/**
 * The output boundary for the Browse Tutors Use Case.
 */

public interface BrowseTutorsOutputBoundary {
    /**
     * Prepares the success view for the Browse Tutors Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(BrowseTutorsOutputData outputData);

    /**
     * Prepares the failure view for the Browse Tutors Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}
