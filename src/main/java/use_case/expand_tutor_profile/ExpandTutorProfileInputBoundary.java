package use_case.expand_tutor_profile;

/**
 * Input Boundary for actions related to displaying a detailed profile of a tutor
 */
public interface ExpandTutorProfileInputBoundary {
    /**
     * Executes Expand Tutor Profile Use Case
     * @param expandTutorProfileInputData input data
     */
    void execute(ExpandTutorProfileInputData expandTutorProfileInputData);
}
