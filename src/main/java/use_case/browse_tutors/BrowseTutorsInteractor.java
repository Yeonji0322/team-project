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
    private final BrowseTutorsUserDataAccessInterface browseTutorsUserDataAccessObject;
    private final BrowseTutorsOutputBoundary browseTutorsPresenter;

    public BrowseTutorsInteractor(BrowseTutorsUserDataAccessInterface browseTutorsUserDataAccessObject,
                                  BrowseTutorsOutputBoundary browseTutorsPresenter) {
        this.browseTutorsUserDataAccessObject = browseTutorsUserDataAccessObject;
        this.browseTutorsPresenter = browseTutorsPresenter;
    }

    @Override
    public void execute(BrowseTutorsInputData browseTutorsInputData) {
        //all tutors in db
        final List<Tutor> tutors = browseTutorsUserDataAccessObject.getTutors();
        //tutors that apply to filters
        final List<Tutor> filteredTutors = new ArrayList<>();

        //check all filters for all tutors, using helper methods
        for (Tutor tutor : tutors) {
            if ((this.checkPrograms(tutor, browseTutorsInputData)) && (this.checkCourses(tutor, browseTutorsInputData))
            && (this.checkRating(tutor, browseTutorsInputData)) && (this.checkRate(tutor, browseTutorsInputData))) {
                filteredTutors.add(tutor);
            }
        }

        //to put into output data, since entities can't go there
        final List<Map<String, Map<String, Object>>> filteredTutorsDisplayInfo = new ArrayList<>();

        //format info in tutor
        //could be better...maybe every attribute is its own output data field and the keys are usernames?
        for (Tutor tutor : filteredTutors) {
            Map<String, Object> attributes = new HashMap<>();
            attributes.put("display name", tutor.getTutorName());
            attributes.put("year", tutor.getYear());
            attributes.put("programs", tutor.getPrograms());
            attributes.put("courses", tutor.getCourses());
            attributes.put("rating", tutor.getRating());
            attributes.put("rate", tutor.getRate());
            Map<String, Map<String, Object>> tutorDisplayInfo = new HashMap<>();
            tutorDisplayInfo.put("tutor", attributes);
            filteredTutorsDisplayInfo.add(tutorDisplayInfo);
        }

        final BrowseTutorsOutputData browseTutorsOutputData = new BrowseTutorsOutputData(filteredTutorsDisplayInfo);
        //browseTutorsPresenter.prepareSuccessView(browseTutorsOutputData);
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
