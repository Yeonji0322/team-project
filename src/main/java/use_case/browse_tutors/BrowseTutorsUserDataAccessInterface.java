package use_case.browse_tutors;

import entity.Tutor;

import java.util.List;

/**
 * DAO interface for Browse Tutors Use Case
 */
public interface BrowseTutorsUserDataAccessInterface {

    /**
     * Returns a list of all tutors in the database
     * @return list of all tutors in the database
     */
    List<Tutor> getTutors();
}
