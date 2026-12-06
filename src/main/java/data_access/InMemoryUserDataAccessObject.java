package data_access;

import entity.Tutor;
import entity.User;
import use_case.browse_tutors.BrowseTutorsDataAccessInterface;
import use_case.display_saved_tutors.DisplaySavedTutorsDataAccessInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * In-memory implementation of the DAO for storing user data. This implementation does
 * NOT persist data between runs of the program.
 */
public class InMemoryUserDataAccessObject implements BrowseTutorsDataAccessInterface,
        DisplaySavedTutorsDataAccessInterface {

    private final Map<String, User> users = new HashMap<>();

    private String currentUsername;

    public void save(User user) {
        users.put(user.getUsername(), user);
    }

    public User getUser(String username) {
        return users.get(username);
    }

    @Override
    public List<Tutor> getTutors() {
        List<Tutor> tutors = new ArrayList<>();
        for (User user : users.values()) {
            if (user instanceof Tutor) {
                tutors.add((Tutor) user);
            }
        }
        return tutors;
    }
}