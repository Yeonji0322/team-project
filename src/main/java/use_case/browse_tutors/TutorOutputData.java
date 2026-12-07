package use_case.browse_tutors;

import java.util.List;

public class TutorOutputData {
    private String username;
    private String displayName;
    private int year;
    private List<String> programs;
    private List<String> courses;
    private float rating;
    private float rate;

    public TutorOutputData(String username, String displayName,
                           int year, List<String> programs,
                           List<String> courses, float rating, float rate) {
        this.username = username;
        this.displayName = displayName;
        this.year = year;
        this.programs = programs;
        this.courses = courses;
        this.rating = rating;
        this.rate = rate;
    }

    public String getUsername() {
        return username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getYear() {
        return year;
    }

    public List<String> getPrograms() {
        return programs;
    }

    public List<String> getCourses() {
        return courses;
    }

    public float getRating() {
        return rating;
    }

    public float getRate() {
        return rate;
    }
}