package use_case.display_saved_tutors;

import use_case.browse_tutors.TutorOutputData;

import java.util.List;

public class DisplaySavedTutorsOutputData {
    private final List<TutorOutputData> savedTutors;
    private final String currentUserUsername;

    public DisplaySavedTutorsOutputData(List<TutorOutputData> savedTutors,
                                        String currentUserUsername) {
        this.savedTutors = savedTutors;
        this.currentUserUsername = currentUserUsername;
    }

    public List<TutorOutputData> getSavedTutors() {
        return savedTutors;
    }

    public String getCurrentUserUsername() {
        return currentUserUsername;
    }
}
