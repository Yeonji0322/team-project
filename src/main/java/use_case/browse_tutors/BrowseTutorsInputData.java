package use_case.browse_tutors;

import java.util.List;

/**
 * Input data for Browse Tutors Use Case
 */
public class BrowseTutorsInputData {
    private final List<String> requiredPrograms;
    private final List<String> requiredCourses;
    private final float minRating;
    private final float maxRate;
    //to keep track of current user for saving tutors from browse tutors
    private final String currentUserUsername;

    public BrowseTutorsInputData(List<String> requiredPrograms, List<String> requiredCourses,
                                 float minRating, float maxRate,  String currentUserUsername) {
        this.requiredPrograms = requiredPrograms;
        this.requiredCourses = requiredCourses;
        this.minRating = minRating;
        this.maxRate = maxRate;
        this.currentUserUsername = currentUserUsername;
    }

    List<String> getRequiredPrograms() {
        return requiredPrograms;
    }

    List<String> getRequiredCourses() {
        return requiredCourses;
    }

    float getMinRating() {
        return minRating;
    }

    float getMaxRate() {
        return maxRate;
    }

    String getCurrentUserUsername() {
        return currentUserUsername;
    }
}
