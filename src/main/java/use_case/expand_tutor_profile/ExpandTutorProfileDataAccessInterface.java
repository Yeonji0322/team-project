package use_case.expand_tutor_profile;

import entities.Tutor;

/**
 * DAO interface for Expand Tutor Profile Use Case
 */
public interface ExpandTutorProfileDataAccessInterface {
    /**
     * Returns a tutor in the database, using their username
     *
     * @return tutor in database
     */
    Tutor getTutor(String username);
}