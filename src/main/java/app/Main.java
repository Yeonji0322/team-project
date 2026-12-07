package app;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        AppBuilder appBuilder = new AppBuilder();
        JFrame application = appBuilder
                .addStudentLoggedInView()
                .addTutorLoggedInView()
                .addProfileCreationView()
                .addBrowseTutorsView()
                .addDisplaySavedTutorsView()
                .addTutorProfileView()
                .addLoggedInUseCase()
                .addProfileCreationUseCase()
                .addLeaveReviewUseCase()
                .addEditReviewUseCase()
                .addBrowseTutorsUseCase()
                .addDisplaySavedTutorsUseCase()
                .addExpandTutorProfileUseCase()
                .addSaveTutorUseCase()
                .addRemoveTutorUseCase()
                .build();
        //removed application pack method, since it just sets it to smallest preferred sizes
        //good to use it for things like srp (something else rather than the builder is in charge of sizing)
        //but I don't think we need it now
        application.setVisible(true);
    }
}