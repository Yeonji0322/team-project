package interface_adapter.browse_tutors;

import java.util.List;

/**
 * A class containing basic information about a tutor, to be displayed in a list
 */
public class TutorListElement {
    private final String displayName;
    private final String year;
    private final List<String> programs;
    private final List<String> courses;
    private final String rating;
    private final String rate;

    public TutorListElement(String displayName, String year, List<String> programs,
                            List<String> courses, String rating, String rate) {
        this.displayName = displayName;
        this.year = year;
        this.programs = programs;
        this.courses = courses;
        this.rating = rating;
        this.rate = rate;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getYear() {
        return year;
    }

    public List<String> getPrograms() {
        return programs;
    }

    public List<String> getCourses() {
        return courses;
    }

    public String getRating() {
        return rating;
    }

    public String getRate() {
        return rate;
    }
}
