package use_case.browse_tutors;

import entity.Tutor;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

/**
 * Interactor for Browse Tutors Use Case
 */
public class BrowseTutorsInteractor implements  BrowseTutorsInputBoundary {
    private final BrowseTutorsDataAccessInterface browseTutorsDataAccessObject;
    private final BrowseTutorsOutputBoundary browseTutorsPresenter;

    public BrowseTutorsInteractor(BrowseTutorsDataAccessInterface browseTutorsUserDataAccessObject,
                                  BrowseTutorsOutputBoundary browseTutorsPresenter) {
        this.browseTutorsDataAccessObject = browseTutorsUserDataAccessObject;
        this.browseTutorsPresenter = browseTutorsPresenter;
    }

    @Override
    public void execute(BrowseTutorsInputData browseTutorsInputData) {
        //all tutors in db
        final List<Tutor> tutors = browseTutorsDataAccessObject.getTutors();
        //tutors that apply to filters
        final List<Tutor> filteredTutors = new ArrayList<>();

        //check all filters for all tutors, using helper methods
        for (Tutor tutor : tutors) {
            if ((this.checkPrograms(tutor, browseTutorsInputData)) && (this.checkCourses(tutor, browseTutorsInputData))
            && (this.checkRating(tutor, browseTutorsInputData)) && (this.checkRate(tutor, browseTutorsInputData))) {
                filteredTutors.add(tutor);
            }
        }

        //to put into output data, since entities can't go there **changed to map from list
        final Map<String, Map<String, Object>> filteredTutorsDisplayInfo = new HashMap<>();

        //format info in tutor
        //could be better...maybe every attribute is its own output data field and the keys are usernames?
        for (Tutor tutor : filteredTutors) {
            Map<String, Object> attributes = new HashMap<>();
            attributes.put("display name", tutor.getTutorName());
            attributes.put("year", tutor.getYear());
            attributes.put("programs", tutor.getPrograms());
            attributes.put("courses", tutor.getCourses());
            attributes.put("rating", Float.toString(tutor.getRating()));
            attributes.put("rate", Float.toString(tutor.getRate()));
            filteredTutorsDisplayInfo.put("tutor", attributes);
        }

        final String currentUserUsername = browseTutorsInputData.getCurrentUserUsername();

        final BrowseTutorsOutputData browseTutorsOutputData = new BrowseTutorsOutputData(filteredTutorsDisplayInfo,
                currentUserUsername, browseTutorsInputData.getRequiredPrograms(), browseTutorsInputData.getRequiredPrograms(),
                browseTutorsInputData.getMinRating(), browseTutorsInputData.getMaxRate());
        browseTutorsPresenter.prepareSuccessView(browseTutorsOutputData);
    }

    /**
     * the following are helper methods
     */

    boolean checkPrograms(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        for (String requiredProgram : browseTutorsInputData.getRequiredPrograms()) {
            for (String tutorProgram : tutor.getPrograms()){
                if (!(requiredProgram.equals(tutorProgram))) { return false; }
            }
        }
        return true;
    }

    boolean checkCourses(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        for (String requiredCourse : browseTutorsInputData.getRequiredCourses()) {
            for (String tutorCourse : tutor.getCourses()){
                if (!(requiredCourse.equals(tutorCourse))) { return false; }
            }
        }
        return true;
    }

    boolean checkRating(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        return (tutor.getRating() >= browseTutorsInputData.getMinRating());
    }

    boolean checkRate(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        if (browseTutorsInputData.getMaxRate() < 0) { return true; }
        else {
            return (tutor.getRate() < browseTutorsInputData.getMaxRate());
        }
    }
}
