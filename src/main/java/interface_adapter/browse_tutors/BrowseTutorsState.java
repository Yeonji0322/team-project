package interface_adapter.browse_tutors;

import java.util.List;

/**
 * The State information representing the logged-in user, applied filters, and displayed tutors' usernames.
 */
public class BrowseTutorsState {
    //current user (so saving tutors is possible after selection)
    private String currentUserUsername;

    //filters
    private List<String> requiredPrograms;
    private List<String> requiredCourses;
    private String minRating;
    private String maxRate;

    //all tutors displayed
    private List<TutorListElement> tutors;
    //need list of tutor usernames for lookup later
    private List<String> tutorUsernames;

    private String notFloatError;

    public String getNotFloatError() {
        return notFloatError;
    }

    public void setNotFloatError(String notFloatError) {
        this.notFloatError = notFloatError;
    }

    public String getCurrentUserUsername() {
        return currentUserUsername;
    }

    public void setCurrentUserUsername(String username) {
        this.currentUserUsername = username;
    }

    public List<String> getRequiredPrograms() {
        return requiredPrograms;
    }

    public void setRequiredPrograms(List<String> requiredPrograms) {
        this.requiredPrograms = requiredPrograms;
    }

    public List<String> getRequiredCourses() {
        return requiredCourses;
    }

    public void setRequiredCourses(List<String> requiredCourses) {
        this.requiredCourses = requiredCourses;
    }

    public String getMinRating() {
        return minRating;
    }

    public void setMinRating(String minRating) {
        this.minRating = minRating;
    }

    public String getMaxRate() {
        return maxRate;
    }

    public void setMaxRate(String maxRate) {
        this.maxRate = maxRate;
    }

    public List<TutorListElement> getTutors() {
        return tutors;
    }

    public void setTutors(List<TutorListElement> tutors) {
        this.tutors = tutors;
    }

    public List<String> getTutorUsernames() {
        return tutorUsernames;
    }

    public void setTutorUsernames(List<String> tutorUsernames) {
        this.tutorUsernames = tutorUsernames;
    }
}