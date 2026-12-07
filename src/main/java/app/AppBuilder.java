package app;

import java.awt.*;
import javax.swing.*;

import database.InMemoryReviewDataAccessObject;
import database.InMemoryUserDataAccessObject;
import entities.UserFactory;
import interface_adapter.ViewManagerModel;
import interface_adapter.browse_tutors.BrowseTutorsController;
import interface_adapter.browse_tutors.BrowseTutorsPresenter;
import interface_adapter.browse_tutors.BrowseTutorsViewModel;
import interface_adapter.display_saved_tutors.DisplaySavedTutorsController;
import interface_adapter.display_saved_tutors.DisplaySavedTutorsPresenter;
import interface_adapter.display_saved_tutors.DisplaySavedTutorsViewModel;
import interface_adapter.edit_review.EditReviewController;
import interface_adapter.edit_review.EditReviewPresenter;
import interface_adapter.edit_review.EditReviewViewModel;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileController;
import interface_adapter.expand_tutor_profile.ExpandTutorProfilePresenter;
import interface_adapter.expand_tutor_profile.ExpandTutorProfileViewModel;
import interface_adapter.leave_review.LeaveReviewController;
import interface_adapter.leave_review.LeaveReviewPresenter;
import interface_adapter.leave_review.LeaveReviewViewModel;
import interface_adapter.logged_in.*;
import interface_adapter.profile_creation.ProfileCreationController;
import interface_adapter.profile_creation.ProfileCreationPresenter;
import interface_adapter.profile_creation.ProfileCreationViewModel;
import interface_adapter.remove_saved_tutor.RemoveSavedTutorController;
import interface_adapter.remove_saved_tutor.RemoveSavedTutorPresenter;
import interface_adapter.save_tutor.SaveTutorController;
import interface_adapter.save_tutor.SaveTutorPresenter;
import use_case.browse_tutors.BrowseTutorsDataAccessInterface;
import use_case.browse_tutors.BrowseTutorsInteractor;
import use_case.display_saved_tutors.DisplaySavedTutorsDataAccessInterface;
import use_case.display_saved_tutors.DisplaySavedTutorsInteractor;
import use_case.edit_review.EditReviewInteractor;
import use_case.expand_tutor_profile.ExpandTutorProfileDataAccessInterface;
import use_case.expand_tutor_profile.ExpandTutorProfileInteractor;
import use_case.leave_review.LeaveReviewInteractor;
import use_case.logged_in.LoggedInInteractor;
import use_case.profile_creation.ProfileCreationInteractor;
import use_case.remove_saved_tutor.RemoveSavedTutorDataAccessInterface;
import use_case.remove_saved_tutor.RemoveSavedTutorInteractor;
import use_case.save_tutor.SaveTutorDataAccessInterface;
import use_case.save_tutor.SaveTutorInteractor;
import view.*;

public class AppBuilder {
    private final JPanel cardPanel = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    private final ViewManagerModel viewManagerModel = new ViewManagerModel();

    private final StudentLoggedInViewModel studentLoggedInViewModel = new StudentLoggedInViewModel();
    private final TutorLoggedInViewModel tutorLoggedInViewModel = new TutorLoggedInViewModel();
    private final ProfileCreationViewModel profileCreationViewModel = new ProfileCreationViewModel();
    
    private final LeaveReviewViewModel leaveReviewViewModel = new LeaveReviewViewModel();
    private final EditReviewViewModel editReviewViewModel = new EditReviewViewModel();

    private final BrowseTutorsViewModel browseTutorsViewModel = new BrowseTutorsViewModel();
    private final DisplaySavedTutorsViewModel displaySavedTutorsViewModel = new DisplaySavedTutorsViewModel();
    private final ExpandTutorProfileViewModel expandTutorProfileViewModel = new ExpandTutorProfileViewModel();

    private final InMemoryUserDataAccessObject profileDataAccessObject =
            new InMemoryUserDataAccessObject();
    private final UserFactory userFactory = new UserFactory();
    private final InMemoryReviewDataAccessObject reviewDataAccessObject = 
            new InMemoryReviewDataAccessObject();
    private final InMemoryUserDataAccessObject tutorsDataAccessObject =
            new InMemoryUserDataAccessObject();

    private MakeProfileView profileCreationView;
    
    private LeaveReviewPanel leaveReviewPanel;
    private EditReviewPanel editReviewPanel;

    public AppBuilder() {
        cardPanel.setLayout(cardLayout);
        new ViewManager(cardPanel, cardLayout, viewManagerModel);
    }

    private StudentLoggedInView studentLoggedInView;

    public AppBuilder addStudentLoggedInView() {
        studentLoggedInView = new StudentLoggedInView(studentLoggedInViewModel);
        cardPanel.add(studentLoggedInView, studentLoggedInView.getViewName());
        return this;
    }

    private TutorLoggedInView tutorLoggedInView;

    public AppBuilder addTutorLoggedInView() {
        tutorLoggedInView = new TutorLoggedInView(tutorLoggedInViewModel);
        cardPanel.add(tutorLoggedInView, tutorLoggedInViewModel.getViewName());
        return this;
    }

    public AppBuilder addLoggedInUseCase() {
        final LoggedInPresenter presenter = new LoggedInPresenter(
                viewManagerModel, profileCreationViewModel, tutorLoggedInViewModel, browseTutorsViewModel,
                displaySavedTutorsViewModel);
        final LoggedInInteractor interactor = new LoggedInInteractor(presenter);
        final LoggedInController controller = new LoggedInController(interactor);
        studentLoggedInView.setLoggedInController(controller);
        tutorLoggedInView.setLoggedInController(controller);
        return this;
    }

    public AppBuilder addProfileCreationView() {
        profileCreationView = new MakeProfileView(profileCreationViewModel);
        cardPanel.add(profileCreationView, profileCreationView.getViewName());
        return this;
    }

    public AppBuilder addProfileCreationUseCase() {
        final ProfileCreationPresenter presenter = new ProfileCreationPresenter(
                viewManagerModel, profileCreationViewModel,
                studentLoggedInViewModel, tutorLoggedInViewModel);
        final ProfileCreationInteractor interactor = new ProfileCreationInteractor(
                profileDataAccessObject, presenter, userFactory);
        final ProfileCreationController controller = new ProfileCreationController(interactor);
        profileCreationView.setProfileCreationController(controller);
        return this;
    }
    
    public AppBuilder addLeaveReviewUseCase() {
        final LeaveReviewPresenter presenter = new LeaveReviewPresenter(leaveReviewViewModel, 
                editReviewViewModel);
        final LeaveReviewInteractor interactor = new LeaveReviewInteractor(reviewDataAccessObject, 
                presenter);
        final LeaveReviewController controller = new LeaveReviewController(interactor);
        leaveReviewPanel = new LeaveReviewPanel(leaveReviewViewModel, controller);
        
        return this;
    }
    
    public AppBuilder addEditReviewUseCase() {
        final EditReviewPresenter presenter = new EditReviewPresenter(editReviewViewModel, 
                leaveReviewViewModel);
        final EditReviewInteractor interactor = new EditReviewInteractor(reviewDataAccessObject, 
                presenter);
        final EditReviewController controller = new EditReviewController(interactor);
        editReviewPanel = new EditReviewPanel(editReviewViewModel, controller);
        
        JPanel reviewSection = new JPanel();
        reviewSection.setLayout(new BoxLayout(reviewSection, BoxLayout.Y_AXIS));
        reviewSection.add(leaveReviewPanel);
        reviewSection.add(editReviewPanel);
        cardPanel.add(reviewSection, leaveReviewViewModel.getViewName());
        
        return this;
    }

    private BrowseTutorsView browseTutorsView;

    public AppBuilder addBrowseTutorsView() {
        browseTutorsView = new BrowseTutorsView(browseTutorsViewModel);
        cardPanel.add(browseTutorsView, browseTutorsViewModel.getViewName());
        return this;
    }

    public AppBuilder addBrowseTutorsUseCase() {
        final BrowseTutorsPresenter presenter = new BrowseTutorsPresenter(
                browseTutorsViewModel, viewManagerModel);
        final BrowseTutorsInteractor interactor = new BrowseTutorsInteractor(
                (BrowseTutorsDataAccessInterface) tutorsDataAccessObject, presenter);
        final BrowseTutorsController controller = new BrowseTutorsController(interactor);
        browseTutorsView.setBrowseTutorsController(controller);
        return this;
    }

    private DisplaySavedTutorsView displaySavedTutorsView;

    public AppBuilder addDisplaySavedTutorsView() {
        displaySavedTutorsView = new DisplaySavedTutorsView(displaySavedTutorsViewModel);
        cardPanel.add(displaySavedTutorsView, displaySavedTutorsViewModel.getViewName());
        return this;
    }

    public AppBuilder addDisplaySavedTutorsUseCase() {
        final ExpandTutorProfilePresenter presenter = new ExpandTutorProfilePresenter(expandTutorProfileViewModel,
                viewManagerModel);
        final ExpandTutorProfileInteractor interactor = new ExpandTutorProfileInteractor(
                (ExpandTutorProfileDataAccessInterface) tutorsDataAccessObject, presenter);
        final ExpandTutorProfileController controller = new ExpandTutorProfileController(interactor);
        displaySavedTutorsView.setExpandTutorProfileController(controller);
        return this;
    }

    private TutorProfileView tutorProfileView;

    public AppBuilder addTutorProfileView() {
        tutorProfileView = new TutorProfileView(expandTutorProfileViewModel);
        cardPanel.add(tutorProfileView, expandTutorProfileViewModel.getViewName());
        return this;
    }

    public AppBuilder addExpandTutorProfileUseCase() {
        final SaveTutorPresenter presenter2 = new SaveTutorPresenter(expandTutorProfileViewModel,
                viewManagerModel);
        final RemoveSavedTutorPresenter presenter1 = new RemoveSavedTutorPresenter(expandTutorProfileViewModel,
                viewManagerModel);
        final RemoveSavedTutorInteractor interactor1 = new RemoveSavedTutorInteractor(
                (RemoveSavedTutorDataAccessInterface) tutorsDataAccessObject, presenter1);
        final SaveTutorInteractor interactor2 = new SaveTutorInteractor(
                (SaveTutorDataAccessInterface) tutorsDataAccessObject, presenter2);
        final RemoveSavedTutorController controller1 = new RemoveSavedTutorController(interactor1);
        final SaveTutorController controller2 = new SaveTutorController(interactor2);
        tutorProfileView.setRemoveSavedTutorController(controller1);
        tutorProfileView.setSaveTutorController(controller2);
        return this;
    }

    public AppBuilder addSaveTutorUseCase() {
        final SaveTutorPresenter presenter = new SaveTutorPresenter(expandTutorProfileViewModel,
                viewManagerModel);
        final SaveTutorInteractor interactor = new SaveTutorInteractor(
                (SaveTutorDataAccessInterface) tutorsDataAccessObject, presenter);
        final SaveTutorController controller = new SaveTutorController(interactor);
        return this;
    }

    public AppBuilder addRemoveTutorUseCase() {
        final RemoveSavedTutorPresenter presenter = new RemoveSavedTutorPresenter(expandTutorProfileViewModel,
                viewManagerModel);
        final RemoveSavedTutorInteractor interactor = new RemoveSavedTutorInteractor(
                (RemoveSavedTutorDataAccessInterface) tutorsDataAccessObject, presenter);
        final RemoveSavedTutorController controller = new RemoveSavedTutorController(interactor);
        return this;
    }

    public JFrame build() {
        final JFrame frame = new JFrame("Tutor Advertising Platform");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);
        frame.setLocationRelativeTo(null);
        frame.add(cardPanel);

        // THIS IS TEMPORARY!! pretending someone's logged in until integrated with login system.
        studentLoggedInViewModel.getState().setUsername("testuser");

        viewManagerModel.setState(studentLoggedInViewModel.getViewName());
        viewManagerModel.notifyViewChanged();
        return frame;
    }
}