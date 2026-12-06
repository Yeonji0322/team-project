package interface_adapter.browse_tutors;

import java.util.List;
import java.util.Map;

/**
 * The State information representing the logged-in user, applied filters, and displayed tutors' usernames.
 */
public class BrowseTutorsState {
    //current user (so saving tutors is possible after selection)
    private String currentUserUsername;

    //filters
    private List<String> requiredPrograms;
    private List<String> requiredCourses;
    private float minRating;
    private float maxRate;

    //all tutors displayed
    private Map<String, Map<String, Object>> filteredTutorsDisplayInfo;

    //does this need a copy constructor?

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

    public float getMinRating() {
        return minRating;
    }

    public void setMinRating(float minRating) {
        this.minRating = minRating;
    }

    public float getMaxRate() {
        return maxRate;
    }

    public void setMaxRate(float maxRate) {
        this.maxRate = maxRate;
    }

    public Map<String, Map<String, Object>> getFilteredTutorsDisplayInfo() {
        return filteredTutorsDisplayInfo;
    }

    public void setFilteredTutorsDisplayInfo(Map<String, Map<String, Object>> filteredTutorsDisplayInfo) {
        this.filteredTutorsDisplayInfo = filteredTutorsDisplayInfo;
    }
}
/*
    public LoggedInState(LoggedInState copy) {
        username = copy.username;
        password = copy.password;
        passwordError = copy.passwordError;
    }

    // Because of the previous copy constructor, the default constructor must be explicit.
    public LoggedInState() {

    }