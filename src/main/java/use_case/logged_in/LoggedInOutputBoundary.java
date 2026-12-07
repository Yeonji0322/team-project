package use_case.logged_in;

public interface LoggedInOutputBoundary {
    void switchToProfileCreationView();
    void switchToEditProfileView();
    void switchToBrowseTutorsView();
    void switchToDisplaySavedTutorsView();
}
