package use_case.remove_saved_tutor;

/**
 * Input data for Remove Tutor Use Case
 */
public class RemoveSavedTutorInputData {
    private final String currentUserUsername;
    private final String tutorUsername;

    public RemoveSavedTutorInputData(String currentUserUsername, String tutorUsername) {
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