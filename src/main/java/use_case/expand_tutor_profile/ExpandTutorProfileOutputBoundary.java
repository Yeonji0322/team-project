package use_case.expand_tutor_profile;

/**
 * The output boundary for the Expand Tutor Profile Use Case.
 */
public interface ExpandTutorProfileOutputBoundary {
    /**
     * Prepares the success view for the Expand Tutor Profile Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(ExpandTutorProfileOutputData outputData);

    /**
     * Prepares the failure view for the Expand Tutor Profile Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}