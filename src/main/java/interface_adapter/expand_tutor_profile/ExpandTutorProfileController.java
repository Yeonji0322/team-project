package interface_adapter.expand_tutor_profile;

import use_case.expand_tutor_profile.ExpandTutorProfileInputBoundary;
import use_case.expand_tutor_profile.ExpandTutorProfileInputData;

public class ExpandTutorProfileController {
    private final ExpandTutorProfileInputBoundary expandTutorProfileInteractor;

    public ExpandTutorProfileController(ExpandTutorProfileInputBoundary expandTutorProfileInputBoundary) {
        this.expandTutorProfileInteractor = expandTutorProfileInputBoundary;
    }

    /**
     * Executes Expand Tutor Profile Use Case
     * @param currentUserUsername username of the current user
     * @param tutorUsername the username of the tutor to open the profile of
     */
    public void execute(String currentUserUsername, String tutorUsername) {
        final ExpandTutorProfileInputData expandTutorProfileInputData =
                new ExpandTutorProfileInputData(currentUserUsername, tutorUsername);

        expandTutorProfileInteractor.execute(expandTutorProfileInputData);
    }
}