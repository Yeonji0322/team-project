package interface_adapter.display_saved_tutors;

import interface_adapter.browse_tutors.TutorListElement;

import java.util.List;

/**
 * The State information representing the logged-in user, applied filters, and displayed tutors' usernames.
 */
public class DisplaySavedTutorsState {
    //all tutors displayed
    private List<TutorListElement> savedTutors;
    private List<String> savedTutorUsernames;
    //current user username
    private String currentUserUsername;

    public String getCurrentUserUsername() {
        return currentUserUsername;
    }

    public void setCurrentUserUsername(String currentUserUsername) {
        this.currentUserUsername = currentUserUsername;
    }

    public List<TutorListElement> getTutors() {
        return savedTutors;
    }

    public void setTutors(List<TutorListElement> savedTutors) {
        this.savedTutors = savedTutors;
    }

    public List<String> getTutorUsernames() {
        return savedTutorUsernames;
    }

    public void setTutorUsernames(List<String> savedTutorUsernames) {
        this.savedTutorUsernames = savedTutorUsernames;
    }
}