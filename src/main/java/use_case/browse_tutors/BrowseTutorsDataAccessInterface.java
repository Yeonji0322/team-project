package use_case.browse_tutors;

import entities.Tutor;

import java.util.List;

/**
 * DAO interface for Browse Tutors Use Case
 */
public interface BrowseTutorsDataAccessInterface {

    /**
     * Returns a list of all tutors in the database
     * @return list of all tutors in the database
     */
    List<Tutor> getTutors();
}
