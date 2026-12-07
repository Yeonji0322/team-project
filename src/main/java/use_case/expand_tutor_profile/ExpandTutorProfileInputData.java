package use_case.expand_tutor_profile;

/**
 * Input data for Expand Tutor Profile Use Case
 */
public class ExpandTutorProfileInputData {
    private final String currentUserUsername;
    private final String tutorUsername;

    public ExpandTutorProfileInputData(String currentUserUsername, String tutorUsername) {
        this.currentUserUsername = currentUserUsername;
        this.tutorUsername = tutorUsername;
    }

    String getCurrentUserUsername() {
        return currentUserUsername;
    }

    String getTutorUsername() {
        return tutorUsername;
    }
}