package use_case.save_tutor;

import entities.User;

/**
 * DAO interface for Save Tutor Use Case
 */
public interface SaveTutorDataAccessInterface {
    /**
     * Returns a user in the database, using their username
     * @return user in database
     */
    User getUser(String username);

    /**
     * Returns whether a user exists, from username
     * @return boolean of if a user exists
     */
    boolean existsByName(String username);

    /**
     * Adds a tutor to a user's list of saved tutors
     * @param user the user who wants to save a tutor
     * @param tutorUsername the username of the tutor to be saved
     */
    void addTutor(User user, String tutorUsername);
}