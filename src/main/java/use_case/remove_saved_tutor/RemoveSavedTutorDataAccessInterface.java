package use_case.remove_saved_tutor;

import entities.User;

/**
 * DAO interface for Remove Tutor Use Case
 */
public interface RemoveSavedTutorDataAccessInterface {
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
     * Removes a tutor from a user's list of saved tutors
     * @param user the user who wants to remove a tutor
     * @param tutorUsername the username of the tutor to be removed
     */
    void removeTutor(User user, String tutorUsername);
}