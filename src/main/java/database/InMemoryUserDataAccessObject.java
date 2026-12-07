package database;

import entities.Tutor;
import entities.User;
import use_case.browse_tutors.BrowseTutorsDataAccessInterface;
import use_case.display_saved_tutors.DisplaySavedTutorsDataAccessInterface;
import use_case.expand_tutor_profile.ExpandTutorProfileDataAccessInterface;
import use_case.profile_creation.ProfileUserDataAccessInterface;
import use_case.remove_saved_tutor.RemoveSavedTutorDataAccessInterface;
import use_case.save_tutor.SaveTutorDataAccessInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory implementation of the DAO for storing user data. This implementation does
 * NOT persist data between runs of the program.
 * this is not done yet btw lmaoo !!!!
 */
public class InMemoryUserDataAccessObject implements ProfileUserDataAccessInterface, BrowseTutorsDataAccessInterface,
        DisplaySavedTutorsDataAccessInterface, ExpandTutorProfileDataAccessInterface,
        RemoveSavedTutorDataAccessInterface, SaveTutorDataAccessInterface {

    private final Map<String, Tutor> tutors = new HashMap<>();
    private final Map<String, User> users = new HashMap<>();

    private String currentUsername;
    private String password;

    @Override
    public boolean existsByName(String identifier) {
        return tutors.containsKey(identifier);
    }

    @Override
    public void save(Tutor tutor) {
        tutors.put(tutor.getTutorName(), tutor);
    }

    @Override
    public String getCurrentUsername() {
        return currentUsername;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public void save(User user) {
        users.put(user.getUsername(), user);
    }

    public User getUser(String username) {
        return users.get(username);
    }

    @Override
    public void addTutor(User user, String tutorUsername) {
        Tutor tutor = getTutor(tutorUsername);
        user.addSavedTutor(tutor);
    }

    @Override
    public void removeTutor(User user, String tutorUsername) {
        Tutor tutor = getTutor(tutorUsername);
        user.removeSavedTutor(tutor);
    }

    @Override
    public List<Tutor> getTutors() {
        /*
        List<Tutor> tutors = new ArrayList<>();
        for (User user : users.values()) {
            if (user instanceof Tutor) {
                tutors.add((Tutor) user);
            }
        }
        return tutors;
         */

        return new ArrayList<>(tutors.values());
    }

    @Override
    public Tutor getTutor(String username) {
        User user = users.get(username);
        if (user instanceof Tutor) {
            return (Tutor) user;
        }
        else {
            return null;
        }
    }
}
