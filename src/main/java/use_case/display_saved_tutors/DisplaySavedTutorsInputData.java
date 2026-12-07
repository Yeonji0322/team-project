package use_case.display_saved_tutors;

/**
 * Input data for Browse Tutors Use Case
 */
public class DisplaySavedTutorsInputData {
    private final String currentUserUsername;

    public DisplaySavedTutorsInputData(String currentUserUsername) {
        this.currentUserUsername = currentUserUsername;
    }

    String getCurrentUserUsername() {
        return currentUserUsername;
    }
}
