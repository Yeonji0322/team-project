package use_case.expand_tutor_profile;

import java.util.List;

public class ExpandTutorProfileOutputData {
    private final String displayName;
    private final List<String> programs;
    private final int year;
    private final float rate;
    private final List<String> courses;
    private final String description;
    private final String contact;

    private final String currentUserUsername;
    private final String tutorUsername;

   public ExpandTutorProfileOutputData(
           String displayName, List<String> programs, int year, float rate,
           List<String> courses, String description, String contact,
           String currentUserUsername, String tutorUsername) {
       this.displayName = displayName;
       this.programs = programs;
       this.year = year;
       this.rate = rate;
       this.courses = courses;
       this.description = description;
       this.contact = contact;

       this.currentUserUsername = currentUserUsername;
       this.tutorUsername = tutorUsername;
   }

   public String getCurrentUserUsername() {
       return currentUserUsername;
   }

   public String getTutorUsername() {
       return tutorUsername;
   }

   public String getDisplayName() {
       return displayName;
   }

   public List<String> getPrograms() {
       return programs;
   }

   public int getYear() {
       return year;
   }

   public float getRate() {
       return rate;
   }

   public List<String> getCourses() {
       return courses;
   }

   public String getDescription() {
       return description;
   }

   public String getContact() {
       return contact;
   }
}