package use_case.save_tutor;

/**
 * Input data for Save Tutor Use Case
 */
public class SaveTutorInputData {
    private final String currentUserUsername;
    private final String tutorUsername;

    public SaveTutorInputData(String currentUserUsername, String tutorUsername) {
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