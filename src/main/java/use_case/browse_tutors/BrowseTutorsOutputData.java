package use_case.browse_tutors;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BrowseTutorsOutputData {
    private final Map<String, Map<String, Object>> filteredTutorsDisplayInfo;
    private final String currentUserUsername;
    private final List<String> requiredPrograms;
    private final List<String> requiredCourses;
    private final float minRating;
    private final float maxRate;

    public BrowseTutorsOutputData(Map<String, Map<String, Object>> filteredTutorsDisplayInfo,
                                  String currentUserUsername,
                                  List<String> requiredPrograms,List<String> requiredCourses,
                                  float minRating, float maxRate) {
        this.filteredTutorsDisplayInfo = filteredTutorsDisplayInfo;
        this.currentUserUsername = currentUserUsername;
        this.requiredPrograms = requiredPrograms;
        this.requiredCourses = requiredCourses;
        this.minRating = minRating;
        this.maxRate = maxRate;
    }

    public Map<String, Map<String, Object>> getFilteredTutorsDisplayInfo() {
        return filteredTutorsDisplayInfo;
    }

    public String getCurrentUserUsername() {
        return currentUserUsername;
    }

    public List<String> getRequiredPrograms() {
        return requiredPrograms;
    }

    public List<String> getRequiredCourses() {
        return requiredCourses;
    }

    public float getMinRating() {
        return minRating;
    }

    public float getMaxRate() {
        return maxRate;
    }
}
