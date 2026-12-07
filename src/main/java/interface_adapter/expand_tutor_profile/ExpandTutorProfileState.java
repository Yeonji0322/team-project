package interface_adapter.expand_tutor_profile;

import java.util.List;

/**
 * The State information representing the displayed tutor's profile.
 */
public class ExpandTutorProfileState {
    private String displayName;
    private List<String> programs;
    private String year;
    private String rate;
    private List<String> courses;
    private String description;
    private String contact;

    private boolean saved;
    private String successMessage;
    private String notFoundError;

    private String currentUserUsername;
    private String tutorUsername;

    public void setTutorUsername(String tutorUsername) {
        this.tutorUsername = tutorUsername;
    }

    public String getTutorUsername() {
        return tutorUsername;
    }

    public void setCurrentUserUsername(String currentUserUsername) {
        this.currentUserUsername = currentUserUsername;
    }

    public String getCurrentUserUsername() {
        return currentUserUsername;
    }

   public void setSaved(boolean saved) {
       this.saved = saved;
   }

   public boolean isSaved() {
       return saved;
   }

    public String getSuccessMessage() {
        return successMessage;
    }

    public void setSuccessMessage(String successMessage) {
        this.successMessage = successMessage;
    }

    public void setNotFoundError(String error) {
        this.notFoundError = error;
    }

    public String getNotFoundError() {
        return notFoundError;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public List<String> getPrograms() {
        return programs;
    }

    public void setPrograms(List<String> programs) {
        this.programs = programs;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}