package interface_adapter.browse_tutors;

import java.util.List;

public class BrowseTutorsState {
    //filters
    private List<String> requiredPrograms;
    private List<String> requiredCourses;
    private float minRating;
    private float maxRate;

    //all tutors displayed
    private List<String> tutorsUsernames;
}
