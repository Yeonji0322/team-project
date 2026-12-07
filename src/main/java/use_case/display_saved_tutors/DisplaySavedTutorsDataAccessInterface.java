package use_case.display_saved_tutors;

import entities.User;

/**
 * DAO interface for Display Saved Tutors Use Case
 */
public interface DisplaySavedTutorsDataAccessInterface {

    /**
     * Returns a user in the database, using their username
     * @return user in database
     */
    User getUser(String username);
}
