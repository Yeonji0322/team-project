package use_case.browse_tutors;

import java.util.List;

public class BrowseTutorsOutputData {
    private final List<TutorOutputData> tutors;
    private final String currentUserUsername;
    private final List<String> requiredPrograms;
    private final List<String> requiredCourses;
    private final float minRating;
    private final float maxRate;

    public BrowseTutorsOutputData(List<TutorOutputData> tutors,
                                  String currentUserUsername,
                                  List<String> requiredPrograms, List<String> requiredCourses,
                                  float minRating, float maxRate) {
        this.tutors = tutors;
        this.currentUserUsername = currentUserUsername;
        this.requiredPrograms = requiredPrograms;
        this.requiredCourses = requiredCourses;
        this.minRating = minRating;
        this.maxRate = maxRate;
    }

    public List<TutorOutputData> getTutors() {
        return tutors;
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
