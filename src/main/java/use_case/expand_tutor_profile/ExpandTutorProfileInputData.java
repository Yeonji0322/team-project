package use_case.expand_tutor_profile;

/**
 * Input data for Expand Tutor Profile Use Case
 */
public class ExpandTutorProfileInputData {
    private final String tutorUsername;

    public ExpandTutorProfileInputData(String tutorUsername) {
        this.tutorUsername = tutorUsername;
    }

    String getTutorUsername() {
        return tutorUsername;
    }
}