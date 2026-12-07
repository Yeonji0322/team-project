package use_case.browse_tutors;

import entities.Tutor;

import java.util.List;
import java.util.ArrayList;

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
        System.out.println("INTERACTOR EXECUTED");

        float maxRateFloat;
        if (browseTutorsInputData.getMaxRate() == null) {
            maxRateFloat = -1;
        }
        else if (!this.isFloat(browseTutorsInputData.getMaxRate())) {
            browseTutorsPresenter.prepareFailView("Must be a numerical price in CAD.");
        }
        else {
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

            final List<TutorOutputData> tutorOutputDataList = new ArrayList<>();

            for (Tutor tutor : filteredTutors) {
                //put data into a simplified tutor object to reach interface adapter layer
                TutorOutputData tutorOutputData = new TutorOutputData(
                        tutor.getUsername(), tutor.getTutorName(), tutor.getYear(), tutor.getPrograms(),
                        tutor.getCourses(), tutor.getRating(), tutor.getRate());

                //add individual tutor output data into use case output data object
                tutorOutputDataList.add(tutorOutputData);
            }

            final String currentUserUsername = browseTutorsInputData.getCurrentUserUsername();

            final BrowseTutorsOutputData browseTutorsOutputData = new BrowseTutorsOutputData(tutorOutputDataList,
                    currentUserUsername, browseTutorsInputData.getRequiredPrograms(), browseTutorsInputData.getRequiredPrograms(),
                    browseTutorsInputData.getMinRating(), Float.parseFloat(browseTutorsInputData.getMaxRate()));
            browseTutorsPresenter.prepareSuccessView(browseTutorsOutputData);
        }
    }

    /**
     * the following are helper methods
     */

    private boolean checkPrograms(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        if (browseTutorsInputData.getRequiredPrograms().isEmpty()) {
            return true;
        }
        for (String requiredProgram : browseTutorsInputData.getRequiredPrograms()) {
            for (String tutorProgram : tutor.getPrograms()){
                if (!(requiredProgram.equals(tutorProgram))) { return false; }
            }
        }
        return true;
    }

    private boolean checkCourses(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        if (browseTutorsInputData.getRequiredCourses().isEmpty()) {
            return true;
        }
        for (String requiredCourse : browseTutorsInputData.getRequiredCourses()) {
            for (String tutorCourse : tutor.getCourses()){
                if (!(requiredCourse.equals(tutorCourse))) { return false; }
            }
        }
        return true;
    }

    private boolean checkRating(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        return (tutor.getRating() >= browseTutorsInputData.getMinRating());
    }

    private boolean checkRate(Tutor tutor, BrowseTutorsInputData browseTutorsInputData) {
        float maxRate = Float.parseFloat(browseTutorsInputData.getMaxRate());
        if (maxRate < 0) { return true; }
        else {
            return (tutor.getRate() < maxRate);
        }
    }

    private boolean isFloat(String s) {
        try {
            Float.parseFloat(s);
            return true;
        }
        catch (NumberFormatException e) {
            return false;
        }
    }
}
