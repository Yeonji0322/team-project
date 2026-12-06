package interface_adapter.display_saved_tutors;

import java.util.Map;

/**
 * The State information representing the logged-in user, applied filters, and displayed tutors' usernames.
 */
public class DisplaySavedTutorsState {
    //all tutors displayed
    private Map<String, Map<String, Object>> savedTutorsDisplayInfo;

    //does this need a copy constructor?

    public Map<String, Map<String, Object>> getSavedTutorsDisplayInfo() {
        return savedTutorsDisplayInfo;
    }

    public void setSavedTutorsDisplayInfo(Map<String, Map<String, Object>> savedTutorsDisplayInfo) {
        this.savedTutorsDisplayInfo = savedTutorsDisplayInfo;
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

 */