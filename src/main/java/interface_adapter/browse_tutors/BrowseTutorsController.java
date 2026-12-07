package interface_adapter.browse_tutors;

import use_case.browse_tutors.BrowseTutorsInputBoundary;
import use_case.browse_tutors.BrowseTutorsInputData;

import java.util.List;

public class BrowseTutorsController {
    private final BrowseTutorsInputBoundary browseTutorsInteractor;

    public  BrowseTutorsController(BrowseTutorsInputBoundary browseTutorsInteractor) {
        this.browseTutorsInteractor = browseTutorsInteractor;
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
                        int minRating, String maxRate, String currentUserUsername) {
        System.out.println("CONTROLLER EXECUTED");

        final BrowseTutorsInputData browseTutorsInputData = new BrowseTutorsInputData(
                requiredPrograms, requiredCourses, minRating,
                maxRate, currentUserUsername);

        browseTutorsInteractor.execute(browseTutorsInputData);
    }
}
