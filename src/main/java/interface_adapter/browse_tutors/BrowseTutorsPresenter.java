package interface_adapter.browse_tutors;

import interface_adapter.browse_tutors.BrowseTutorsViewModel;
import use_case.browse_tutors.BrowseTutorsOutputBoundary;
import use_case.browse_tutors.BrowseTutorsOutputData;

/**
 * the Presenter for the Browse Tutors Use Case
 */
public class BrowseTutorsPresenter implements BrowseTutorsOutputBoundary {
    private final BrowseTutorsViewModel browseTutorsViewModel;

    public BrowseTutorsPresenter(BrowseTutorsViewModel browseTutorsViewModel) {
        this.browseTutorsViewModel = browseTutorsViewModel;
    }

    @Override
    public void prepareSuccessView(BrowseTutorsOutputData response) {
        ;
    }
}
