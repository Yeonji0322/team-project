package use_case.display_saved_tutors;

import java.util.List;
import java.util.Map;

public class DisplaySavedTutorsOutputData {
    private final Map<String, Map<String, Object>> savedTutorsDisplayInfo;
    private final String currentUserUsername;

    public DisplaySavedTutorsOutputData(Map<String, Map<String, Object>> filteredTutorsDisplayInfo,
                                        String currentUserUsername) {
        this.savedTutorsDisplayInfo = filteredTutorsDisplayInfo;
        this.currentUserUsername = currentUserUsername;
    }

    public Map<String, Map<String, Object>> getSavedTutorsDisplayInfo() {
        return savedTutorsDisplayInfo;
    }

    public String getCurrentUserUsername() {
        return currentUserUsername;
    }
}
