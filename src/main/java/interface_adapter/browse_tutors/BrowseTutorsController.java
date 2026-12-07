package interface_adapter.browse_tutors;

import use_case.browse_tutors.BrowseTutorsInputBoundary;
import use_case.browse_tutors.BrowseTutorsInputData;

import java.util.List;

public class BrowseTutorsController {
    private final BrowseTutorsInputBoundary browseTutorsUseCaseInteractor;

    public  BrowseTutorsController(BrowseTutorsInputBoundary browseTutorsUseCaseInteractor) {
        this.browseTutorsUseCaseInteractor = browseTutorsUseCaseInteractor;
    }

    /**
     * Executes Browse Tutors Use Case
     * @param requiredPrograms the programs that the user filtered for
     * @param requiredCourses the programs that the user filtered for
     * @param minRating the minimum rating that the user filtered for
     * @param maxRate the maximum price per hour that the user filtered for
     * @param currentUserUsername the username of the current user
     */
    public void execute(List<String> requiredPrograms, List<String> requiredCourses,
                        String minRating, String maxRate, String currentUserUsername) {
        final BrowseTutorsInputData browseTutorsInputData = new BrowseTutorsInputData(
                requiredPrograms, requiredCourses, Float.parseFloat(minRating),
                Float.parseFloat(maxRate), currentUserUsername);

        browseTutorsUseCaseInteractor.execute(browseTutorsInputData);
    }
}
